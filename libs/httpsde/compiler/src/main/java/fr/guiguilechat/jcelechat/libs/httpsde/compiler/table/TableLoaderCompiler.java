package fr.guiguilechat.jcelechat.libs.httpsde.compiler.table;

import java.util.Map.Entry;

import com.helger.jcodemodel.AbstractJClass;
import com.helger.jcodemodel.AbstractJType;
import com.helger.jcodemodel.JDefinedClass;
import com.helger.jcodemodel.JExpr;
import com.helger.jcodemodel.JFieldVar;
import com.helger.jcodemodel.JMethod;
import com.helger.jcodemodel.JMod;
import com.helger.jcodemodel.JVar;
import com.helger.jcodemodel.exceptions.JCodeModelException;

import fr.guiguilechat.jcelechat.libs.httpsde.common.ACachedLinesFetcher;
import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.IntegerIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.LongIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.common.caches.StringIndexCache;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.HttpSdeCompiler;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.root.TableSpec;
import fr.guiguilechat.jcelechat.libs.httpsde.compiler.table.schema.JsonProperty;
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

			AbstractJClass parentClass = null;
			Entry<String, JsonProperty> e = table().pkProperty();
			if (e != null) {
				switch (e.getValue().type) {
				case INTEGER -> {
					switch (e.getValue().format) {
					case "int64" -> {
						JMethod m = jdc.method(JMod.PROTECTED, _ref(long.class), "extractId");
						JVar objParam = m.param(tableClass(), "object");
						m.body()._return(JExpr.direct(objParam.name() + "." + e.getKey()));
						parentClass = ref(LongIndexCache.class);
					}
					default -> {
						JMethod m = jdc.method(JMod.PROTECTED, _ref(int.class), "extractId");
						JVar objParam = m.param(tableClass(), "object");
						m.body()._return(JExpr.direct(objParam.name() + "." + e.getKey()));
						parentClass = ref(IntegerIndexCache.class);
					}
					}
				}
				case STRING -> {
					JMethod m = jdc.method(JMod.PROTECTED, _ref(String.class), "extractId");
					JVar objParam = m.param(tableClass(), "object");
					m.body()._return(JExpr.direct(objParam.name() + "." + e.getKey()));
					parentClass = ref(StringIndexCache.class);
				}
				default -> {
					System.out.println(table().name() + " unknown pk type " + e.getValue().type);
					parentClass = ref(ACachedLinesFetcher.class);
				}
				}
			} else {
				System.out.println(table().name() + " no pk found");
				parentClass = ref(ACachedLinesFetcher.class);
			}
			jdc._extends(parentClass.narrow(table().tableClass()));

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
	private final JMethod postCreate = makePostCreate();

	protected JMethod makePostCreate() {
		JMethod ret = loaderClass().method(JMod.PROTECTED, compiler().model().VOID, "postCreate");
		JVar created = ret.param(table().tableClass(), "o");
		ret.body().add(JExpr.invoke(created, compiler().datasourceFieldName()).arg(datasourceField()));
		return ret;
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
		postCreate();
		refInDatasource();
	}

	// @Getter(lazy = true)
	// private final JFieldVar tableURL =
	// tableClass().field(JMod.PUBLIC_STATIC_FINAL, ref(String.class),
	// "RESOURCEURL",
	// JExpr.lit(specification().jsonl.url));
	//

}
