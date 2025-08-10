package jsonResponseValidation;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import jsonResponseValidation.Student;

public class ValidtaeJsonResponse {
	
	//https://reqres.in/api/users?page=2
	
	
	
	@Test
	public void userListResponseBody() {
		
		JSONObject jsonData;
		RestAssured.baseURI="https://reqres.in/api/users?page=2";
		
		RequestSpecification reqSpec=RestAssured.given().header("x-api-key", "reqres-free-v1");
		
		Response resp=reqSpec.get();
		
		/*String jsonResp=resp.getBody().asPrettyString();
		
		
		assertEquals(jsonResp.contains("Emma"),true,"Json doesnt contains EMMA");*/
		

		ResponseBody respBody=resp.getBody();
		//JSONObject respJsonObject=new JSONObject();
		JsonPath jsonPath=respBody.jsonPath();
		
		//System.out.println(jsonPath.get("data[4].email").toString());
		
		System.out.println(jsonPath.get("data[4].email").toString());
		
		Assert.assertEquals(false, jsonPath.get("data[4].email").toString());
		
	}

}
