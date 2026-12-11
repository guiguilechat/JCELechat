package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeBonus;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class EtypeBonus
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/typeBonus.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public int iconID;
    public Object[] miscBonuses;
    public Object[] roleBonuses;
    public Object[] types;

    private volatile Eicons icon;

    public Eicons icon() {
        Eicons ret = this.icon;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.icon;
                if (ret == null) {
                    ret = catalog().icons().byId(iconID);
                    this.icon = ret;
                }
            }
        }
        return ret;
    }
}
