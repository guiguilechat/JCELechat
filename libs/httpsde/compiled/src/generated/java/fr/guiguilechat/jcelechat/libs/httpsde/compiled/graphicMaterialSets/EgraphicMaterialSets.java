package fr.guiguilechat.jcelechat.libs.httpsde.compiled.graphicMaterialSets;

import java.math.BigDecimal;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EgraphicMaterialSets
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261211T110725Z/graphicMaterialSets.schema.json";
    /**
     * PK field
     */
    public int materialSetID;
    public EgraphicMaterialSets.Color colorHull;
    public EgraphicMaterialSets.Color colorPrimary;
    public EgraphicMaterialSets.Color colorSecondary;
    public EgraphicMaterialSets.Color colorWindow;
    public String custommaterial1;
    public String custommaterial2;
    public String description;
    public String material1;
    public String material2;
    public String material3;
    public String material4;
    public String resPathInsert;
    public String sofFactionName;
    public String sofPatternName;
    public String sofRaceHint;

    public class Color {
        public BigDecimal r;
        public BigDecimal g;
        public BigDecimal b;
        public BigDecimal a;
    }
}
