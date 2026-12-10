package fr.guiguilechat.jcelechat.libs.httpsde.compiler;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

import com.helger.jcodemodel.AbstractJType;
import com.helger.jcodemodel.JCodeModel;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JExpr;
import com.helger.jcodemodel.JFieldVar;
import com.helger.jcodemodel.JMethod;
import com.helger.jcodemodel.JMod;
import com.helger.jcodemodel.JPackage;
import com.helger.jcodemodel.exceptions.JCodeModelException;

import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.RootSchema;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.TableSpec;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.TableCompiler;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonProperty;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

/// stateful builder
@RequiredArgsConstructor
@Getter
@Accessors(fluent = true)
public class HttpSdeCompiler {

	private final JCodeModel model;
	private final RootSchema root;
	private final String rootPackageName;

	@Getter(lazy = true)
	private final JPackage rootPackage = model._package(rootPackageName);

	@Getter(lazy = true)
	private final JDefinedClass dataSourceClass = makeDataSourceClass();

	protected JDefinedClass makeDataSourceClass() {
		try {
			JDefinedClass jdc = rootPackage()._class("SDECatalog");
			jdc.field(JMod.PUBLIC_STATIC_FINAL, jdc, "INSTANCE", JExpr._new(jdc));
			return jdc;
		} catch (JCodeModelException e) {
			throw new RuntimeException(e);
		}
	}

	/// abstract datasourced class with a datasource field, to resolve
	/// other elements
	@Getter(lazy = true)
	private final JDefinedClass aDataSourcedClass = makeADataSourcedClass();

	protected JDefinedClass makeADataSourcedClass() {
		try {
			JDefinedClass jdc = rootPackage()._class(JMod.PUBLIC | JMod.ABSTRACT, "ACataloged");
			JFieldVar datasourceField = jdc.field(JMod.PRIVATE, dataSourceClass(), "catalog");

			// datasource getter
			jdc.method(JMod.PUBLIC, dataSourceClass(), "catalog").body()._return(datasourceField);
			// and setter
			JMethod setter = jdc.method(JMod.PUBLIC, model().VOID, "catalog");
			setter.body().assign(JExpr.refthis(datasourceField), setter.param(dataSourceClass(), "catalog"));

			return jdc;
		} catch (JCodeModelException e) {
			throw new RuntimeException(e);
		}
	}

	/// compile data of the tables discovered
	private final LinkedHashMap<String, TableCompiler> tableData = new LinkedHashMap<>();

	/// get the class representing a root resource.
	public AbstractJType resourceType(String resourceName) {
		return tableData().get(resourceName).tableClass();
	}

	///

	/// main call, compiles the schema into the JCM.
	public void generateJCM() {
		addBaseClasses();
		discoverTables();
		preProcessTables();
		processTables();
	}

	/// create the main, shared classes
	protected void addBaseClasses() {
		dataSourceClass();
		aDataSourcedClass();
	}

	///

	protected void discoverTables() {
		for (Entry<String, TableSpec> e : root.tables.entrySet()) {
			discoverTable(e.getKey(), e.getValue());
		}
	}

	protected void discoverTable(String tableName, TableSpec t) {
		tableData.put(tableName, new TableCompiler(this, tableName, t));
	}

	/// create a package for a table, following its name
	public JPackage classPackage(String tableName) {
		return rootPackage().subPackage(tableName);
	}

	///

	/// retrieve tables common defs
	protected void preProcessTables() {
		for (TableCompiler tc : tableData.values()) {
			preProcessTable(tc);
		}
	}

	protected LinkedHashMap<String, ArrayList<JsonProperty>> allDefs = new LinkedHashMap<>();

	protected void preProcessTable(TableCompiler tc) {
		for (Entry<String, JsonProperty> e : tc.schema().$defs.entrySet()) {
			allDefs.computeIfAbsent(e.getKey(), _ -> new ArrayList<>()).add(e.getValue());
		}
	}

	///

	// create the fieds in the tables
	protected void processTables() {
		for (TableCompiler tc : tableData.values()) {
			processTable(tc);
		}
	}

	protected void processTable(TableCompiler tc) {
			tc.addFields();
			tc.addLoader();
	}

}
