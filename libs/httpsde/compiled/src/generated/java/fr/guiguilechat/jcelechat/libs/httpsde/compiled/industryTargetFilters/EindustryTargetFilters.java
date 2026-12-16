package fr.guiguilechat.jcelechat.libs.httpsde.compiled.industryTargetFilters;

import java.util.List;
import java.util.stream.IntStream;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories.Ecategories;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;

public class EindustryTargetFilters
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/industryTargetFilters.schema.json";
    /**
     * PK field
     */
    public int targetFilterID;
    public int[] categoryIDs;
    public int[] groupIDs;
    public String name;

    @Override
    public int hashCode() {
        return (int) targetFilterID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EindustryTargetFilters) obj).targetFilterID == targetFilterID;
    }

    private volatile List<Ecategories> categories;

    public List<Ecategories> categories() {
        List<Ecategories> ret = this.categories;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.categories;
                if (ret == null) {
                    ret = IntStream.of(categoryIDs).mapToObj(catalog().categories()::byId).toList();
                    this.categories = ret;
                }
            }
        }
        return ret;
    }

    private volatile List<Egroups> groups;

    public List<Egroups> groups() {
        List<Egroups> ret = this.groups;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.groups;
                if (ret == null) {
                    ret = IntStream.of(groupIDs).mapToObj(catalog().groups()::byId).toList();
                    this.groups = ret;
                }
            }
        }
        return ret;
    }
}
