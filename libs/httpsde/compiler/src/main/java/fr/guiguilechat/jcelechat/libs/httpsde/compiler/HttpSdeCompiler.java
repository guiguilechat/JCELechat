package fr.guiguilechat.jcelechat.libs.httpsde.compiler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

import com.helger.jcodemodel.JCodeModel;

import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.RootSchema;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.TableSpec;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.TableCompiling;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

/// stateful builder
@RequiredArgsConstructor
@Getter
@Accessors(fluent = true)
public class HttpSdeCompiler {

	private final String rootPackage;

	JCodeModel model = null;
	private final List<TableCompiling> tableData = new ArrayList<>();

	public void apply(JCodeModel model, RootSchema root) {
		this.model = model;
		for (Entry<String, TableSpec> e : root.tables.entrySet()) {
			apply(e.getKey(), e.getValue());
		}
		processTables();
	}

	protected void apply(String tableName, TableSpec t) {
		TableCompiling tc = new TableCompiling(tableName, t);
		tableData.add(tc);
	}

	protected void processTables() {

		for (TableCompiling tc : tableData) {
			System.out.println(tc.name() + " : " + tc.specification().jsonl.recordSchemaUrl);
			tc.schema();
			System.out.println("\textras\t" + tc.schema()._extras.keySet());
		}
	}

}
