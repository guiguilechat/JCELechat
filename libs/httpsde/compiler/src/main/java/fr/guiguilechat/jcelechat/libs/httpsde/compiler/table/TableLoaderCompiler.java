package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table;

import com.helger.jcodemodel.AbstractJClass;
import com.helger.jcodemodel.AbstractJType;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JExpr;
import com.helger.jcodemodel.JFieldVar;
import com.helger.jcodemodel.JMethod;
import com.helger.jcodemodel.JMod;
import com.helger.jcodemodel.exceptions.JCodeModelException;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.HttpSdeCompiler;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.TableSpec;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

@RequiredArgsConstructor
@Getter
@Accessors(fluent = true)
public class TableLoaderCompiler {

	private final TableCompiler table;

	protected JDefinedClass tableClass() {
		return table().tableClass();
	}

	protected TableSpec specification() {
		return table().specification();
	}

	protected HttpSdeCompiler compiler() {
		return table().compiler();
	}

	protected AbstractJType _ref(Class<?> cl) {
		return table()._ref(cl);
	}

	protected AbstractJClass ref(Class<?> cl) {
		return table().ref(cl);
	}

	@Getter(lazy = true)
	private final JDefinedClass loaderClass = makeLoaderClass();

	protected JDefinedClass makeLoaderClass() {
		try {
			JDefinedClass jdc = tableClass()._package()._class(JMod.PUBLIC, "L" + table().name());
			jdc._extends(ref(ACachedLinesFetcher.class).narrow(table().tableClass()));
			JMethod fetchURL = jdc.method(JMod.PROTECTED, ref(String.class), "fetchURL");
			fetchURL.body()._return(JExpr.lit(specification().jsonl.url));
			return jdc;
		} catch (JCodeModelException e) {
			throw new RuntimeException(e);
		}
	}

	@Getter(lazy = true)
	private final JFieldVar datasourceField =
			loaderClass().field(JMod.PRIVATE | JMod.FINAL, compiler().dataSourceClass(), "datasource");

	@Getter(lazy = true)
	private final JMethod datasourceGetter = makeDataSourceGetter();

	protected JMethod makeDataSourceGetter() {
		JMethod ret = loaderClass().method(JMod.PUBLIC, compiler().dataSourceClass(), "datasource");
		ret.body()._return(datasourceField());
		return ret;
	}

	/// sole constructor for the loader, with a
	@Getter(lazy = true)
	private final JMethod constructor = makeConstructor();

	protected JMethod makeConstructor() {
		JMethod cons = loaderClass().constructor(JMod.PUBLIC);
		cons.body().add(JExpr.invokeSuper().arg(JExpr.dotClass(table().tableClass())));
		cons.body().assign(JExpr.refthis(datasourceField()), cons.param(compiler().dataSourceClass(), "datasource"));
		return cons;
	}

	@Getter(lazy = true)
	private final JMethod refInDatasource = makeRefInDatasource();

	protected JMethod makeRefInDatasource() {
		JFieldVar field =
				compiler().dataSourceClass().field(JMod.PRIVATE_FINAL, loaderClass(), table().name(),
						JExpr._new(loaderClass()).arg(JExpr._this()));
		JMethod meth = compiler().dataSourceClass().method(JMod.PUBLIC, loaderClass(), table.name());
		meth.body()._return(field);
		return meth;
	}

	/// Add the datasource field, a constructor with a datasource param ;
	/// Then a loader access in the datasource class, as a private final field and a
	/// getter.
	public void addDataSource() {
		constructor();
		datasourceGetter();
		refInDatasource();
		schemaURL();
	}

	// @Getter(lazy = true)
	// private final JFieldVar tableURL =
	// tableClass().field(JMod.PUBLIC_STATIC_FINAL, ref(String.class),
	// "RESOURCEURL",
	// JExpr.lit(specification().jsonl.url));
	//
	@Getter(lazy = true)
	private final JFieldVar schemaURL =
			loaderClass().field(JMod.PUBLIC_STATIC_FINAL, ref(String.class), "SCHEMAURL",
					JExpr.lit(specification().jsonl.recordSchemaUrl));

}
