package fr.guiguilechat.jcelechat.libs.httpsde.compiled.expertSystems;

import java.util.List;
import java.util.stream.IntStream;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class EexpertSystems
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261216T110833Z/expertSystems.schema.json";
    /**
     * PK field
     */
    public int typeID;
    public int[] associatedShipTypes;
    public int durationDays;
    public boolean hidden;
    public String internalName;
    public boolean retired;
    public EexpertSystems.ExpertSystemsSkillsGranted[] skillsGranted;

    @Override
    public int hashCode() {
        return (int) typeID;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EexpertSystems) obj).typeID == typeID;
    }

    public class ExpertSystemsSkillsGranted {
        public int typeID;
        public int level;

        private volatile Etypes type;

        public Etypes type() {
            Etypes ret = this.type;
            if (ret == null) {
                synchronized (this)
                {
                    ret = this.type;
                    if (ret == null) {
                        ret = catalog().types().byId(typeID);
                        this.type = ret;
                    }
                }
            }
            return ret;
        }
    }

    private volatile Etypes type;

    public Etypes type() {
        Etypes ret = this.type;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.type;
                if (ret == null) {
                    ret = catalog().types().byId(typeID);
                    this.type = ret;
                }
            }
        }
        return ret;
    }

    private volatile List<Etypes> associatedShips;

    public List<Etypes> associatedShips() {
        List<Etypes> ret = this.associatedShips;
        if (ret == null) {
            synchronized (this)
            {
                ret = this.associatedShips;
                if (ret == null) {
                    ret = IntStream.of(associatedShipTypes).mapToObj(catalog().types()::byId).toList();
                    this.associatedShips = ret;
                }
            }
        }
        return ret;
    }
}
