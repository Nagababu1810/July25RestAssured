package RequestResponseSpeciationConcept;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class RequestSpecTest {

	@Test
	public void reqResSpecTest() {
		
		RequestSpecification requestSepc =	
		 RestAssured.given().log().all()
		.baseUri("https://jsonplaceholder.typicode.com")
		.header("Content-Type","application/json");
		
		
		
		//post
		requestSepc.get("/Post")
		.then().log().all()
		.statusCode(200);
		
		
		//comments
		requestSepc
		.body(" {\r\n"
				+ "    \"userId\": 1,\r\n"
				+ "    \"id\": 1,\r\n"
				+ "    \"title\": \"This is API testing\",\r\n"
				+ "    \"body\": \"I like API testing\"\r\n"
				+ "  }")
		.post("/post")
		.then().log().all()
		.statusCode(201);
		
		
		//create a post
		
		requestSepc.get("/comments")
		.then().log().all()
		.statusCode(200);
	}	
	
	
	
	//gorest APIs
	@Test
	public void gorestApiTest() {
		
	RequestSpecification gorestresqSpec=
		RestAssured.given().log().all()
		.baseUri("https://gorest.co.in")
		.header("Content-Type","application/json")
		.header("Authrazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c");
		
	
	
	//all users
	gorestresqSpec.get("/public/v2/users")
	.then().log().all()
	.statusCode(200);
	
	
	//single user
	gorestresqSpec.get("/public/v2/users/8194951")
	.then().log().all()
	.statusCode(200);
	
	}
}
