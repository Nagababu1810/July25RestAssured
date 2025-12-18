package CreateUserWithPostAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

public class CreateUserAPITest {
	
	public String getRandomEmailid() {
		return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
	}
	
	@Test
	public void CreatuserTest() throws IOException {
		
		RestAssured.baseURI ="https://gorest.co.in";
		
		
		String emailId =getRandomEmailid();
		
		//convert json file content to string
		String rawJson = new String(Files.readAllBytes(Paths.get("C:\\Users\\Naga Babu\\eclipse-workspace-1\\July25RestAssured\\resources\\Jsons\\user.json")));
		String updatedJson = rawJson.replace("{{email}}",emailId);
		
		System.out.println("-----------------------------------PostCall-----------------------------");
		
		int userid = given().log().all()
		.header("Authorization","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.contentType(ContentType.JSON)
		.body(updatedJson)
		.when().log().all()
		.post("/public/v2/users")
		.then()
		.assertThat()
		.statusCode(201)
		.extract()
		.path("id");
		
		System.out.println("user id"+userid);
		
		
		System.out.println("------------------------------GetCall------------------------------------");
		given().log().all()
		.header("Authorization","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when()
		.get("/public/v2/users/"+userid)
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.body("id",equalTo(userid))
		.body("name",equalTo("Api Automation"))
		.body("email",equalTo(emailId));
		
			
			
		
	
	}
	
	

}
