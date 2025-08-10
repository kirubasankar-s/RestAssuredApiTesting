package restAssuredScenarios;

import org.testng.Assert;
import org.testng.annotations.Test;

//import io.restassured.RestAssured;
//use below import if you dont want to use the restassured class
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class TestCaseGet02 {
	
	String Site="https://reqres.in";
	String ep1="/api/users?page=2";//example of content filtering
	
	@Test
	public void testcase2() {
		String getURL=Site+ep1;		
		Response res=get(getURL);		
		System.out.println("Response body: \n"+res.asString());
	    System.out.println("Response Status Code: \n"+res.getStatusCode());
	    System.out.println("Response header: \n"+res.getHeaders());
	    System.out.println("Response Time: \n"+res.getTime());
	    
	    //Assert.assertEquals(200, res.getStatusCode());
	    
	    int actualStatusCode=200;
	    int expectedStatusCode=res.getStatusCode();
	    Assert.assertEquals(actualStatusCode,expectedStatusCode);
	    
		
	}
	
	@Test
	public void testcase3usingGerkin() {
		
	 baseURI="https://reqres.in/api/users";
	 given().queryParam("page", 2)
	 .when().get()
	 .then().statusCode(200);
		
	}

}
