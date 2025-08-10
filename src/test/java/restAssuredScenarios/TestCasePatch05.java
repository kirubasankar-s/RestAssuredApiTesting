	package restAssuredScenarios;

	import org.json.simple.JSONObject;
	import org.testng.annotations.Test;

	import io.restassured.RestAssured;
	import io.restassured.http.ContentType;

public class TestCasePatch05 {
	


		@Test
		public void patchTestExample() {
		
		JSONObject jsonData=new JSONObject();
		jsonData.put("name", "Rajesh");
		jsonData.put("job", "SDET");
		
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
		header("Content-Type","application/json").
		contentType(ContentType.JSON).
		body(jsonData.toJSONString()).
		when().patch().
		then().statusCode(200).log().all();
		

	}


}
