package fr.guiguilechat.jcelechat.libs.httpsde.compiled.typeLists;

import java.util.List;
import java.util.stream.IntStream;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.categories.Ecategories;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.groups.Egroups;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EtypeLists
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/typeLists.schema.json";
    /**
     * PK field
     */
    public int typeListID;
    public EtypeLists.Localized displayDescription;
    public EtypeLists.Localized displayName;
    public int[] excludedCategoryIDs;
    public int[] excludedGroupIDs;
    public int[] excludedTypeIDs;
    public int[] includedCategoryIDs;
    public int[] includedGroupIDs;
    public int[] includedTypeIDs;
    public String name;

    @Override
    public int hashCode() {
        return (int) typeListID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EtypeLists) obj).typeListID == typeListID;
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

    private volatile List<Ecategories> excludedCategories;

    public List<Ecategories> excludedCategories() {
        List<Ecategories> ret = this.excludedCategories;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.excludedCategories;
                if (ret == null) {
                    ret = IntStream.of(excludedCategoryIDs).mapToObj(catalog().categories()::byId).toList();
                    this.excludedCategories = ret;
                }
            }
        }
        return ret;
    }

    private volatile List<Egroups> excludedGroups;

    public List<Egroups> excludedGroups() {
        List<Egroups> ret = this.excludedGroups;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.excludedGroups;
                if (ret == null) {
                    ret = IntStream.of(excludedGroupIDs).mapToObj(catalog().groups()::byId).toList();
                    this.excludedGroups = ret;
                }
            }
        }
        return ret;
    }

    private volatile List<Etypes> excludedTypes;

    public List<Etypes> excludedTypes() {
        List<Etypes> ret = this.excludedTypes;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.excludedTypes;
                if (ret == null) {
                    ret = IntStream.of(excludedTypeIDs).mapToObj(catalog().types()::byId).toList();
                    this.excludedTypes = ret;
                }
            }
        }
        return ret;
    }

    private volatile List<Ecategories> includedCategories;

    public List<Ecategories> includedCategories() {
        List<Ecategories> ret = this.includedCategories;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.includedCategories;
                if (ret == null) {
                    ret = IntStream.of(includedCategoryIDs).mapToObj(catalog().categories()::byId).toList();
                    this.includedCategories = ret;
                }
            }
        }
        return ret;
    }

    private volatile List<Egroups> includedGroups;

    public List<Egroups> includedGroups() {
        List<Egroups> ret = this.includedGroups;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.includedGroups;
                if (ret == null) {
                    ret = IntStream.of(includedGroupIDs).mapToObj(catalog().groups()::byId).toList();
                    this.includedGroups = ret;
                }
            }
        }
        return ret;
    }

    private volatile List<Etypes> includedTypes;

    public List<Etypes> includedTypes() {
        List<Etypes> ret = this.includedTypes;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.includedTypes;
                if (ret == null) {
                    ret = IntStream.of(includedTypeIDs).mapToObj(catalog().types()::byId).toList();
                    this.includedTypes = ret;
                }
            }
        }
        return ret;
    }
}
