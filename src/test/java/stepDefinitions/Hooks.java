package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;


public class Hooks {
	
	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		//execute this only when place_id is null
		//Write a code that gives you the place_id
		
		StepDefs s1 = new StepDefs();
		
		if(StepDefs.place_id == null) {
			s1.add_place_payload("Garg", "Asia", "Hindi");
			s1.user_calls_with_http_request("addPlaceAPI", "POST");
			s1.verify_place_id_created_maps_to_using("Garg","getPlaceAPI");	
		}
			
		
	}

}
