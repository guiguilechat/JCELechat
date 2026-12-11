package fr.guiguilechat.jcelechat.libs.httpsde.compiled.accountingEntryTypes;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EaccountingEntryTypes
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/accountingEntryTypes.schema.json";
    /**
     * PK field
     */
    public int accountingEntryTypeID;
    public EaccountingEntryTypes.Localized description;
    public String internalName;
    public EaccountingEntryTypes.Localized journalMessage;
    public EaccountingEntryTypes.Localized name;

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
