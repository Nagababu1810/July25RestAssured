package DeserilazationWithJsonArrayresponse;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

public class GetAllProductsTest {

	
	
	@Test
	public void getAllproductTest() {
		
		RestAssured.baseURI = "https://fakestoreapi.com";
		
	Response response=	given()
		.when()
		.get("/products");
		Assert.assertEquals(response.getStatusCode(), 200);
		response.prettyPrint();
		
		ObjectMapper mapper =new ObjectMapper();
		try {
		ProductLombok[] user=mapper.readValue(response.getBody().asString(), ProductLombok[].class);
			
		for(ProductLombok users :user) {
			
			
			System.out.println("id "+users.getId());
			System.out.println("title "+users.getTitle());
			System.out.println("price "+users.getPrice());
			System.out.println("description "+users.getDescription());
			System.out.println("catageroy "+users.getCategory());
			System.out.println("image"+users.getImage());
			
			
			System.out.println("rate"+users.getRating().getRate());
			System.out.println("count "+users.getRating().getCount());
			
			System.out.println("---------------------------------------------------");
			
		}
			
		} catch (JsonMappingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

}
