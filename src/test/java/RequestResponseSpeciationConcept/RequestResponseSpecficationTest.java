package RequestResponseSpeciationConcept;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RequestResponseSpecficationTest {

	RequestSpecification requestSpec,requestQuaryParmSpec;
	ResponseSpecification responseSpec,responseQuaryParmSpec;
	
	@BeforeTest
	public void setup() {
		
	    requestSpec=given().log().all()
		.baseUri("https://gorest.co.in")
		.header("Authrazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.header("Content-Type","application/json");
	    
	    
	    requestQuaryParmSpec = given().log().all()
	    		.baseUri("https://gorest.co.in")
	    		.header("Authrazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
	    		.header("Content-Type","application/json")
	    		.queryParam("name", "nagababu")
	    		.queryParam("status","active");
	    
		
	   responseSpec =expect()
	    .statusCode(200)
	    .header("ContentType","application/json;charset=utf-8")
	    .header("Server", "cloudflare")
	    .time(lessThan(5000L));
	   
	   
	   responseQuaryParmSpec = expect()
			   .statusCode(401)
				.header("Content-Type", "application/json; charset=utf-8")
				.header("Server", "cloudflare")
				.time(lessThan(2000L))
				.body("message", equalTo("Invalid token"));
	    	

	    		
	}
	@Test
	public void getUserTest() {
		
		requestSpec.get("/public/v2/users/")
		.then()
		.spec(responseSpec);
		
	}
	
	@Test
	public void getUsersWithQueryParamTest() {
		requestQuaryParmSpec
				.get("/public/v2/users/")
					.then()
						.spec(responseSpec);
	
	
}
}
