package resources;

import java.util.ArrayList;
import java.util.List;

import stepDefinitions.Add;
import stepDefinitions.Location;

public class TestDataBuild {

	public Add addPlacePayload(String name, String address, String language) {
		Add p = new Add();
		Location l = new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		p.setLocation(l);
		p.setAccuracy(50);
		p.setName(name);
		p.setPhone_number("(+91) 983 893 3937");
		p.setAddress(address);

		List<String> types = new ArrayList<String>();
		types.add("shoe park");
		types.add("shop");

		p.setTypes(types);
		p.setWebsite("http://google.com");
		p.setLanguage(language);
		
		return p;
	}
	
	public String deletePayLoad(String place_id) {
		return "{\n"
				+ "    \"place_id\":\"" + place_id + "\"\n"
				+ "}";
	}

}
