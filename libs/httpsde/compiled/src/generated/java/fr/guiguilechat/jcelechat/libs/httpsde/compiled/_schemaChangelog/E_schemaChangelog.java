package fr.guiguilechat.jcelechat.libs.httpsde.compiled._schemaChangelog;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class E_schemaChangelog
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/_schemaChangelog.schema.json";
    /**
     * PK field
     */
    public long afterBuildNumber;
    public String date;
    public E_schemaChangelog.ChangedTable[] tables;

    @Override
    public int hashCode() {
        return (int) afterBuildNumber;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((E_schemaChangelog) obj).afterBuildNumber == afterBuildNumber;
    }

    public class ChangedField {
        public String field;
        public String change;
        public String renamedFrom;
    }

    public class ChangedTable {
        public String table;
        public String change;
        public String renamedFrom;
        public E_schemaChangelog.ChangedField[] fields;
    }
}
