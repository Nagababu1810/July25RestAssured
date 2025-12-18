package DeserilazationWithJsonArrayresponse;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class GetAllUsersTest {

	@Test
	public void getAlluserTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
	Response response=	given()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.when()
		.get("/public/v2/users/");
	
	response.prettyPrint();
	Assert.assertEquals(response.statusCode(), 200);
	
	ObjectMapper mapper =new ObjectMapper();
	try {
	UserLombok[] user = mapper.readValue(response.getBody().asString(), UserLombok[].class);
	
	for(UserLombok users :user) {
		
			System.out.println("user id:"+users.getId());
			System.out.println("user name:"+users.getName());
			System.out.println("user email:"+users.getEmail());
			System.out.println("user gender:"+users.getGender());
			System.out.println("user status:"+users.getStatus());
			
			System.out.println("--------------------------------------------------");
		//$.[*].price
			// $[?(@.price)]
			//$[?(@.category===electronics)].['title,'description]
			//$[?(@.category === 'electronics')].['title','price']
	}
	
	} catch (JsonMappingException e) {
			
	} catch (JsonProcessingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
		
		
	}
	
	
	
	
	
	
}
