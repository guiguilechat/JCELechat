package fr.guiguilechat.jcelechat.libs.httpsde.compiled.freelanceJobSchemas;

import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonAlias;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.ACataloged;

public class EfreelanceJobSchemas
    extends ACataloged
{
    public static final String SCHEMAURL = "https://sde.evetech.net/tranquility/20261217T111834Z/freelanceJobSchemas.schema.json";
    /**
     * PK field
     */
    public int major;
    public EfreelanceJobSchemas.Schema[] schemas;

    @Override
    public int hashCode() {
        return (int) major;
    }

    @Override
    public boolean equals(Object obj) {
        return obj!= null&&obj.getClass().equals(getClass())&&((EfreelanceJobSchemas) obj).major == major;
    }

    public class Boolean {
        public EfreelanceJobSchemas.Localized choiceLabel;
        @JsonAlias("default")
        public boolean _default;
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public EfreelanceJobSchemas.Option optionFalse;
        public EfreelanceJobSchemas.Option optionTrue;
        public EfreelanceJobSchemas.Localized title;
    }

    public class DeliveryLocation {
        public String[] acceptedValueTypes;
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public int maxEntries;
        public EfreelanceJobSchemas.Localized title;
        public EfreelanceJobSchemas.Localized unsetDescription;
    }

    public class InventoryType {
        public String[] acceptedValueTypes;
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public EfreelanceJobSchemas.Localized title;
        public EfreelanceJobSchemas.Localized unsetDescription;
    }

    public class ItemDelivery {
        public EfreelanceJobSchemas.DeliveryLocation deliveryLocation;
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public EfreelanceJobSchemas.InventoryType inventoryType;
        public EfreelanceJobSchemas.Localized title;
    }

    public class Limit {
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public EfreelanceJobSchemas.Localized title;
        public EfreelanceJobSchemas.Localized unsetDescription;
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

    public class Matcher {
        public String[] acceptedValueTypes;
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public int maxEntries;
        public boolean optional;
        public EfreelanceJobSchemas.Localized title;
        public String type;
        public EfreelanceJobSchemas.Localized unsetDescription;
    }

    public class Multiplier {
        public BigDecimal defaultValue;
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public BigDecimal maxValue;
        public BigDecimal minValue;
        public EfreelanceJobSchemas.Localized title;
        public EfreelanceJobSchemas.Localized unsetDescription;
    }

    public class Option {
        public EfreelanceJobSchemas.Localized description;
        public EfreelanceJobSchemas.Localized title;
    }

    public class Parameter {
        public String key;
        @JsonAlias("boolean")
        public EfreelanceJobSchemas.Boolean _boolean;
        public EfreelanceJobSchemas.ItemDelivery itemDelivery;
        public EfreelanceJobSchemas.Matcher matcher;
    }

    public class Schema {
        public String name;
        public String[] contentTags;
        public EfreelanceJobSchemas.Multiplier contributionMultiplier;
        public EfreelanceJobSchemas.Localized description;
        public String iconID;
        public EfreelanceJobSchemas.Limit maxContributionsPerParticipant;
        public EfreelanceJobSchemas.Limit maxProgressPerContribution;
        public EfreelanceJobSchemas.Parameter[] parameters;
        public EfreelanceJobSchemas.Localized progressDescription;
        public EfreelanceJobSchemas.Localized rewardDescription;
        public EfreelanceJobSchemas.Localized targetDescription;
        public EfreelanceJobSchemas.Localized title;
    }
}
