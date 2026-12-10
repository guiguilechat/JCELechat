package fr.guiguilechat.jcelechat.libs.httpsde.compiled;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStars.EmapStars;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class SDECatalogTest {

	public static void main(String[] args) {
		Etypes type0 = SDECatalog.INSTANCE.types().all().get(0);
		System.out.println("type " + type0.typeID + " : " + type0.name.en);

		EmapStars star0 = SDECatalog.INSTANCE.mapStars().all().get(0);
		System.out.println("star " + star0.starID + " : in solar system " + star0.solarSystemID);
	}

}
