package fr.guiguilechat.jcelechat.libs.httpsde.compiler;

import java.io.IOException;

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

	@Override
	public void build(JCodeModel model, @NonNull ISourcedInputStream source) throws JCodeModelException {
		ObjectMapper mapper = new ObjectMapper();
		try {
			RootSchema root = mapper.readerFor(RootSchema.class).readValue(source.inputStream());
			HttpSdeCompiler compiler = new HttpSdeCompiler(model, root, getRootPackage());
			compiler.generateJCM();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

}
