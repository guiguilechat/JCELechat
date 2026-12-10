package fr.guiguilechat.jcelechat.libs.httpsde.compiled.landmarks;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class Elandmarks
    extends ACataloged
{
    public int landmarkID;
    public Elandmarks.Localized description;
    public int iconID;
    public int locationID;
    public Elandmarks.Localized name;
    public Elandmarks.LandmarksPosition position;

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
}
