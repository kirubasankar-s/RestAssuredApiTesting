package restAssuredScenarios;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class TestCasePost03 {
	
	
	
	@Test
	public void TestPost() {
		/**
		 * {
	    "name": "morpheus",
	    "job": "leader"
	}
		 */
		JSONObject jsonData=new JSONObject();
		jsonData.put("name", "kiruba");
		jsonData.put("job", "Developer");
	
		//Note we need to add the x-api-key as reqres-free-v1 in the header
		RestAssured.baseURI="https://reqres.in/api/users";
		
		RestAssured.given().header("x-api-key", "reqres-free-v1").
		header("Content-Type","application/json").
		contentType(ContentType.JSON).
		body(jsonData.toJSONString()).
		when().post().
		then().statusCode(201).log().all();
	}

}
