package fr.guiguilechat.jcelechat.libs.httpsde.compiled;

public abstract class ACataloged {
    private SDECatalog catalog;

    public SDECatalog catalog() {
        return catalog;
    }

    public void catalog(SDECatalog catalog) {
        this.catalog = catalog;
    }
}
