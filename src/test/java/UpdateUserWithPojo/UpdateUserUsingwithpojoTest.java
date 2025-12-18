package UpdateUserWithPojo;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import CreateUserWithPojo.User;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class UpdateUserUsingwithpojoTest {

	
	
	public String getRandomEmailid() {
		return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
	}
	
	@Test
	public void UpdatedUserId() {
		
	RestAssured.baseURI = "https://gorest.co.in";
		
		String emailId =getRandomEmailid();
		
		//create user for object class
		User user =new User("Nagababu",emailId,"male","active");
		
		System.out.println("------------------------------------PostCall-----------------------------------");
		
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
		
		
		
		System.out.println("------------------------------putCall------------------------------------");
		
		
		user.setName("Nagababu AutomationTester");
		user.setStatus("inactive");
		
		given().log().all()
		.header("Authorization","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.contentType(ContentType.JSON)
		.body(user)
		.when()
		.put("/public/v2/users/"+userId)
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.body("id",equalTo(userId))
		.body("name",equalTo(user.getName()))
		.body("status",equalTo(user.getStatus()))
		.body("email",equalTo(emailId));
		//.body("gender", equalTo(user.getGender()));
		
		
		
		System.out.println("---------------------------------GetCall----------------------------");
		
		
		
		given().log().all()
		.header("Authorization","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.contentType(ContentType.JSON)
		.body(user)
		.when()
		.put("/public/v2/users/"+userId)
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.body("id",equalTo(userId))
		.body("name",equalTo(user.getName()))
		.body("status",equalTo(user.getStatus()))
		.body("email",equalTo(emailId))
		.body("gender", equalTo(user.getGender()));
		
		
		
		
		
		
		
		
	}
}
