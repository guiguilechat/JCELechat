package fr.guiguilechat.jcelechat.libs.httpsde.compiled.accountingEntryTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EaccountingEntryTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/accountingEntryTypes.schema.json";
    /**
     * PK field
     */
    public int accountingEntryTypeID;
    public EaccountingEntryTypes.Localized description;
    public String internalName;
    public EaccountingEntryTypes.Localized journalMessage;
    public EaccountingEntryTypes.Localized name;

    @Override
    public int hashCode() {
        return (int) accountingEntryTypeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EaccountingEntryTypes) obj).accountingEntryTypeID == accountingEntryTypeID;
    }

    public class Localized {
        public String de;
        public String en;
        public String es;
        public String fr;
        public String ja;
        public String ko;
        public String ru;
        public String zh;
    }
}
