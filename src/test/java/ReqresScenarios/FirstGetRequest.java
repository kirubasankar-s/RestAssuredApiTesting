package ReqresScenarios;



import org.testng.TestNG;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;



public class FirstGetRequest {
	
	String Site="https://reqres.in";
	String ep1="/api/users/2";
	
	
	
	@Test
   void testcase01() {
		
		String getURL=Site+ep1;		
		Response res=RestAssured.get(getURL);		
		System.out.println(""+res.asString());
	    System.out.println(""+res.getStatusCode());
   }

}
