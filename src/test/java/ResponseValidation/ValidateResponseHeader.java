package ResponseValidation;

import org.testng.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ValidateResponseHeader {
	
	@Test
	public void validateHeadersofSingleGeturl(){
		RequestSpecification reqspec=RestAssured.given().header("x-api-key", "reqres-free-v1");
		
		reqspec.baseUri("https://reqres.in");
		reqspec.basePath("/api/users/2");
		
		Response resp=reqspec.get();
		
		String ContentType_headerValue=resp.header("Content-Type");
		System.out.println(ContentType_headerValue);
		Headers header_list=resp.headers();
		
		System.out.println("Please find the below headers from the get request");
		for (Header header : header_list) {
			
			System.out.println(header.getName()+":"+header.getValue());
			
		}
		
		String Referrer_Policy=resp.header("Referrer-Policy");
		//assert.assertEquals(Referrer_Policy,"strict-origin-when-cross-origin","we didnt get the expeted output");
		
		Assert.assertEquals(Referrer_Policy, "strict-origin-when-cross-origin","didnt get expected output validation fails");
		
	}

}
