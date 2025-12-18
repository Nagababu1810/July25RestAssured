package GetApiswithBDD;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GoRestApisTest {

	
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
	int userid =js.getInt("id");
	System.out.println("userid is :"+userid);
	//Assert.assertEquals(userid, "8140588");
	
	String username =js.getString("name");
	System.out.println("username is :"+username);
	Assert.assertEquals(username, "Bhishma Mehrotra");
	
	String email =js.getString("email");
	System.out.println("email id is :"+email);
	Assert.assertEquals(email, "mehrotra_bhishma@johnson-mcglynn.example");
	
	String gender =js.getString("gender");
	System.out.println("gender is :"+gender);
	Assert.assertEquals(gender, "male");
	
	String status =js.getString("status");
	System.out.println("userstatus is :"+status);
	Assert.assertEquals(status, "active");
	
	//typecasting
     String tystatus =	(String)js.get("status");
     System.out.println("status is  :"+tystatus);
     
    String tyemail = (String)js.get("email");
    System.out.println("emai is :"+tyemail);
    
   int id= (int)js.get("id");
   System.out.println("user id is :"+id);
	
	
	}

	
	@Test
	public void getAllUserTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
	Response response =	given().log().all()
		      .header("Authroazation","Bearer 0287c7d03e6da668c3d9dc905f4ed73e2b3fc39e63022d7337ae2f77c630074c")
		.when().log().all()
               .get("/public/v2/users");
		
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
	     
	   List<Integer> idList= js.getList("id");
	    System.out.println(idList);
	    
	    List<String> emailList =js.getList("email");
	    System.out.println(emailList);
	    
	    List<String> namesList =js.getList("names");
	    System.out.println(namesList);
	    
	    for(String e:namesList) {
	    	System.out.println(e);
	    	//Assert.assertNotNull(e);
	    }
	
	}

	
	
	
}
