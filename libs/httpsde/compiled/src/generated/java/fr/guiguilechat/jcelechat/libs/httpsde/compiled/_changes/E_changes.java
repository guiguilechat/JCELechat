package fr.guiguilechat.jcelechat.libs.httpsde.compiled._changes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class E_changes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/_changes.schema.json";
    /**
     * PK field
     */
    public String comparedWith;
    public E_changes.Table[] tables;

    @Override
    public int hashCode() {
        return comparedWith.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((E_changes) obj).comparedWith.equals(comparedWith);
    }

    public class Keys {
        public long[] ints;
        public String[] strings;
    }

    public class Table {
        public String table;
        public E_changes.Keys added;
        public E_changes.Keys removed;
        public E_changes.Keys changed;
        public E_changes.Keys changedLocalization;
        public boolean fileAdded;
        public boolean fileRemoved;
        public boolean fileRenamed;
        public boolean schemaChanged;
    }
}
