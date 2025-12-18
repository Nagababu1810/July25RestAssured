package GetApiswithBDD;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetUserWithQuaryParam {

	
	@Test
	public void getUserwithQuaryParmTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
	   given().log().all()
		      .header("Authroazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		      .queryParam("name", "Bhishma Mehrotra")
		      .queryParam("status", "active")
		.when().log().all()
               .get("/public/v2/users")
               .then()
               .assertThat()
               .statusCode(200)
               .and().contentType(ContentType.JSON);
		
		
	}
	
	@Test
	public void getUserwithHashMapQuaryParmTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		Map <String,String> usermap = new HashMap<String, String>();
		usermap.put("name", "Bhishma Mehrotra");
		usermap.put("status", "active");
		usermap.put("gender", "male");
		
	   given().log().all()
		      .header("Authroazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		      .queryParams(usermap)
		      
		.when().log().all()
               .get("/public/v2/users")
               .then()
               .assertThat()
               .statusCode(200)
               .and().contentType(ContentType.JSON);
		
		
	}
}
