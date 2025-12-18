package FakeUserAPITest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreateFakeUserAPITest {

	@Test
	public void CreateFakeUsersTest() {
		
		//create object using lomboktest
	//	FakeUser user= new FakeUser("raju@gmail.com","babu","babu","78569858");
		
		
		FakeUser.Name name=	new FakeUser.Name("Fname","Lname");
	     
	//	FakeUser.Addresses address=new  FakeUser.Addresses("Hyderabad","begumpeta","19-3-6523","500031");
		
	//	new FakeUser.geolocation
		
		//create object using lombokbuilder
		FakeUser user =new FakeUser.FakeUserBuilder()
				.username("Nagababu")
				.password("Nagababu")
				.email("babu@gmail.com")
				.phoneno("78524862452")
				//.address(address)
				.name(name)
				.build();
		
	
		
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		given().log().all()
		.contentType(ContentType.JSON)
		.body(user)
		.when().log().all()
		.post("/users")
		.then()
		.statusCode(201);
		
		
		
	}
}
