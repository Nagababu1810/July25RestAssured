package RequestResponseSpeciationConcept;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecificationTest {

	@Test
	public void getUsersTest() {
		
	ResponseSpecification resSpec =	RestAssured.expect()
		.statusCode(200)
		.header("Content-Type", "applicatin/json");
		//.header("Server", "cloudflar");
		
		
		RestAssured.given().log().all()
		.baseUri("https://gorest.co.in")
		.header("Authrazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when()
		.get("/public/v2/users/")
		.then()
		.spec(resSpec);
		
		
		RestAssured.given().log().all()
		.baseUri("https://gorest.co.in")
		.header("Authrazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when()
		.get("/public/v2/users/8194951")
		.then()
		.spec(resSpec);
	}
	
}
