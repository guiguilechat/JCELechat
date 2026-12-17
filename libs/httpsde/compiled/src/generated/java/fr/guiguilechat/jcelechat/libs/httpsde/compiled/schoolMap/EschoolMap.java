package fr.guiguilechat.jcelechat.libs.httpsde.compiled.schoolMap;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapSolarSystems.EmapSolarSystems;

public class EschoolMap
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/schoolMap.schema.json";
    /**
     * PK field
     */
    public int schoolMapID;
    public int schoolID;
    public int solarSystemID;

    @Override
    public int hashCode() {
        return (int) schoolMapID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EschoolMap) obj).schoolMapID == schoolMapID;
    }

    private volatile EmapSolarSystems solarSystem;

    public EmapSolarSystems solarSystem() {
        EmapSolarSystems ret = this.solarSystem;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.solarSystem;
                if (ret == null) {
                    ret = catalog().mapSolarSystems().byId(solarSystemID);
                    this.solarSystem = ret;
                }
            }
        }
        return ret;
    }
}
