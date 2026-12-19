package ApiTesting;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ApiTests {

	public static void main(String[] args) {
		
		GetRequest();

	}
	
	public static void GetRequest() {
		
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

}
