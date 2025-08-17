package stepDefinitions;

import static io.restassured.RestAssured.given;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.ApiResources;
import resources.TestDataBuild;
import resources.Utils;

import static org.junit.Assert.assertEquals;

import java.io.IOException;

public class StepDefs extends Utils {

	RequestSpecification res;
	ResponseSpecification resSpec;
	Response response;
	TestDataBuild data = new TestDataBuild();
	static String place_id;

	@Given("Add Place Payload {string} {string} {string}")
	public void add_place_payload(String name, String address, String language) throws IOException {
		res = given().spec(requestSpecification()).body(data.addPlacePayload(name, address, language));
	}

	@When("User Calls {string} With {string} HTTP Request")
	public void user_calls_with_http_request(String resource, String method) {
		resSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if (method.equalsIgnoreCase("POST"))
			response = res.when().post(ApiResources.valueOf(resource).getResource());
		else if(method.equalsIgnoreCase("GET"))
			response = res.when().get(ApiResources.valueOf(resource).getResource());
		else if(method.equalsIgnoreCase("DELETE"))
			response = res.when().delete(ApiResources.valueOf(resource).getResource());
			
			
	}

	@Then("The API Call Got Success With Status Code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
		assertEquals(response.getStatusCode(), int1.intValue());

	}

	@Then("{string} In Response Body is {string}")
	public void in_response_body_is(String string, String string2) {
		assertEquals(getJsonPath(response, string), string2);	
	}
	
	@Then("Verify place_id Created Maps To {string} Using {string}")
	public void verify_place_id_created_maps_to_using(String name, String resource) throws IOException {
		place_id = getJsonPath(response, "place_id");
		res = given().spec(requestSpecification()).queryParam("place_id",getJsonPath(response, "place_id"));
		user_calls_with_http_request(resource, "GET");
		assertEquals(getJsonPath(response, "name"), name);
	}
	
	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {
	   res = given().spec(requestSpecification()).body(data.deletePayLoad(place_id));
	}
}
