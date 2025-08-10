package restAssuredScenarios;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class TestCaseDelete06 {
	
	@Test
	public void RestDelete() {

	
		/**Please find previous post response output
		 * {
	    "name": "kiruba",
	    "job": "Developer",
	    "id": "717",
	    "createdAt": "2025-08-02T19:35:25.905Z"
	}
	}
		 */
		

		//Note we need to add the x-api-key as reqres-free-v1 in the header
		RestAssured.baseURI="https://reqres.in/api/users/717";
		
		RestAssured.given().header("x-api-key", "reqres-free-v1").
		when().delete().
		then().statusCode(204).log().all();
	}

}
