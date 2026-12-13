package fr.guiguilechat.jcelechat.libs.httpsde.compiled;

import fr.guiguilechat.jcelechat.libs.httpsde.compiled.mapStars.EmapStars;
import fr.guiguilechat.jcelechat.libs.httpsde.compiled.types.Etypes;

public class SDECatalogTest {

	public static void main(String[] args) {
		Etypes type0 = SDECatalog.INSTANCE.types().all().get(0);
		System.out.println("type " + type0.typeID + " : " + type0.name.en);

		EmapStars star0 = SDECatalog.INSTANCE.mapStars().all().get(0);
		System.out
				.println("star " + star0.starID + " : ss=" + star0.solarSystemID + " age=" + star0.statistics.age);

		Etypes tritanium = SDECatalog.INSTANCE.types().byId(34);
		System.out
				.println(tritanium.name.en + " found with volume " + tritanium.volume + " in group " + tritanium.group().name.en
				+ " in cat " + tritanium.group().category().name.en);


	}

}
