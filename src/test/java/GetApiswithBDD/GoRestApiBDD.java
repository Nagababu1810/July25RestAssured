package GetApiswithBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;

public class GoRestApiBDD {

	
	@Test
	public void getAllUserTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		      .header("Authroazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when().log().all()
               .get("/public/v2/users")
         .then().log().all()
               .assertThat()
                .statusCode(200)
                 .and()
                 .statusLine("HTTP/1.1 200 OK");

	}
	@Test
	public void getSingleUserTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		      .header("Authroazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when().log().all()
               .get("/public/v2/users/8140588")
         .then().log().all()
               .assertThat()
                .statusCode(200)
                 .and()
                 .statusLine("HTTP/1.1 200 OK");

	}
	
	@Test
	public void authTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		      .header("Authorization","Bearer---nagababu")
		.when().log().all()
               .get("/public/v2/users")
         .then().log().all()
               .assertThat()
                .statusCode(401)
                 .and()
                 .statusLine("HTTP/1.1 401 unauthorized");

	}

	
	
	
	
}
