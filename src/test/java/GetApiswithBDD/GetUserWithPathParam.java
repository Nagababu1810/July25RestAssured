package GetApiswithBDD;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetUserWithPathParam {

	
	@Test
	public void getSingleUserTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
	Response response =	given().log().all()
		      .header("Authroazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when().log().all()
               .get("/public/v2/users/8140588");
		
		System.out.println("status code "+response.statusCode());
		System.out.println("status line "+response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		response.prettyPrint();        
		
		String contenttype =response.getHeader("Content-Type");
		System.out.println("Content-Type"+contenttype);
		Assert.assertEquals(contenttype, "application/json; charset=utf-8");
		
		
		//featch the json response body
	JsonPath js=response.jsonPath();
	
	}

	
	
	
}
