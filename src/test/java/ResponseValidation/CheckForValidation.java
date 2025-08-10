package ResponseValidation;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static java.lang.System.out;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class CheckForValidation {
	
	@Test(enabled=false)
	public void checkForValidation() {
		
		baseURI="https://reqres.in/api/users/2";
		
		//RequestSpecitifcation of the request 
		RequestSpecification requestSpecification=given().header("x-api-key", "reqres-free-v1");
		
		//Call get method
		Response response=requestSpecification.get();
		
		ValidatableResponse validateRes=response.then();
		
		out.println("First validation");
		validateRes.statusCode(200);
		
		out.println("Second validation");
		
		validateRes.statusLine("HTTP/1.1 200 OK");
		
		/**
		 * 
		
		//get response code
		int statusCode=validate.st.getStatusCode();
		
		//validate actual status code with expected status code
		assertEquals(200, statusCode);
		
		//get Status
		
		System.out.println(response.getStatusLine());
		
		if (response.getStatusLine().contains("OK")) {
			
		} */
		
		
		
	}
	
	@Test
	
	public void GetSingleUser_bddStyle() {

		baseURI="https://reqres.in/api/users/2";
		
		given()
			.header("x-api-key", "reqres-free-v1")
		.when()
			.get(baseURI)
		.then()
			.statusCode(200).statusLine("HTTP/1.1 200 OK");
		
		
	}

}
