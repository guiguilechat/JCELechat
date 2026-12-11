package fr.guiguilechat.jcelechat.libs.httpsde.compiler;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.helger.jcodemodel.JCodeModel;
import com.helger.jcodemodel.exceptions.JCodeModelException;
import com.helger.jcodemodel.plugin.maven.ICodeModelBuilder;
import com.helger.jcodemodel.plugin.maven.ISourcedInputStream;
import com.helger.jcodemodel.plugin.maven.generators.JCMGen;

import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.RootSchema;

@JCMGen
public class HttpSdeGenerator implements ICodeModelBuilder {

	private String rootPackage = "";

	@Override
	public @Nullable String getRootPackage() {
		return rootPackage;
	}

	@Override
	public void setRootPackage(@Nullable String rootPackage) {
		this.rootPackage = rootPackage;
	}

	public static final String TABLE_PK_TAG_KEY = "tablePkTag";
	public static final String TABLE_CROSS_FIELDS_KEY = "tableCrossFields";

	private Map<String, String> params = new HashMap<>();

	@Override
	public void configure(@NonNull Map<String, String> params) {
		this.params = params;
	}

	@Override
	public void build(JCodeModel model, @NonNull ISourcedInputStream source) throws JCodeModelException {
		ObjectMapper mapper = new ObjectMapper();
		try {
			RootSchema root = mapper.readerFor(RootSchema.class).readValue(source.inputStream());
			HttpSdeCompiler compiler = new HttpSdeCompiler(model, root, getRootPackage());

			compiler.tablePkTag(params.getOrDefault(TABLE_PK_TAG_KEY, "").strip());

			String crossFieldsStr = params.getOrDefault(TABLE_CROSS_FIELDS_KEY, "");
			if (!crossFieldsStr.isBlank()) {
				for (String crossFieldStr : crossFieldsStr.split("\\n|\\r")) {
					String[] crossFieldParts = crossFieldStr.strip().split(":");
					compiler.addCrossField(crossFieldParts[0].strip(), crossFieldParts[1].strip(), crossFieldParts[2].strip(),
							crossFieldParts[3].strip());
				}
			}

			compiler.generateJCM();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

}
