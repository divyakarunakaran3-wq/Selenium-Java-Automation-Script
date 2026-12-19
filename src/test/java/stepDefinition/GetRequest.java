package stepDefinition;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetRequest {

	public static void main(String[] args) {
		
	}
	
	@Given("user set the URL to get the profiles")
	public void user_set_the_url_to_get_the_profiles() {
	   
	RestAssured.baseURI ="https://obscure-pancake-69g7gjqgwqphxw57-3000.app.github.dev";
		
		RestAssured.basePath ="/api";
		
		String Endpoint ="/profiles";
		
		Response response =given().when().get(Endpoint);
		
		int StatusCode = response.getStatusCode();
		
		System.out.println(StatusCode);
		
		Assert.assertEquals(StatusCode, 200);
		
		JsonPath path = new JsonPath(response.asString());
		
		String name = path.getString("data[0].name");
		
		System.out.println(name);
		
	}

	@Given("user pass the endpoint successfully")
	public void user_pass_the_endpoint_successfully() {
	    
	}

	@Then("required headers are successfully passed")
	public void required_headers_are_successfully_passed() {
	   
	}

	@Then("token is generated successfully and passed into headers")
	public void token_is_generated_successfully_and_passed_into_headers() {
	  
	}

	@Then("user perform the get call")
	public void user_perform_the_get_call() {
	    
	}

	@Then("verify response with {int} status code")
	public void verify_response_with_status_code(Integer int1) {
	   
	}

	@Then("check the customer profile is listed")
	public void check_the_customer_profile_is_listed() {
	   
	}


}
