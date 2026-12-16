package fr.guiguilechat.jcelechat.libs.httpsde.compiled.landmarks;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.icons.Eicons;

public class Elandmarks
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/landmarks.schema.json";
    /**
     * PK field
     */
    public int landmarkID;
    public Elandmarks.Localized description;
    public int iconID;
    public int locationID;
    public Elandmarks.Localized name;
    public Elandmarks.LandmarksPosition position;

    @Override
    public int hashCode() {
        return (int) landmarkID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((Elandmarks) obj).landmarkID == landmarkID;
    }

    public class LandmarksPosition {
        public BigDecimal x;
        public BigDecimal y;
        public BigDecimal z;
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
