package CreateUserWithPojo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserUsingPojoTest {
	
	
	public String getRandomEmailid() {
		return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
	}
	
	@Test
	public void CreateUserTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String emailId =getRandomEmailid();
		
		//create user for object class
		User user =new User("Nagababu",emailId,"male","active");
		
		int userId =given().log().all()
		.header("Authorization","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.contentType(ContentType.JSON)
		.body(user)
		.when()
		.post("/public/v2/users")
		.then()
		.assertThat()
		.statusCode(201)
		.extract()
		.path("id");
		
		System.out.println("userid is "+userId);
		
		
		System.out.println("------------------------------GetCall------------------------------------");
		given().log().all()
		.header("Authorization","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when()
		.get("/public/v2/users/"+userId)
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.body("id",equalTo(userId))
		.body("name",equalTo(user.getName()))
		.body("status",equalTo(user.getStatus()))
		.body("email",equalTo(emailId));
		
	}

}
