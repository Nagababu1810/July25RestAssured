package JaywayJsonPathConcept;

import static io.restassured.RestAssured.given;

import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class FakeProductApiTest {

	
	
	@Test
	public void getAllproductusingJsonPathTest() {
			
			RestAssured.baseURI = "https://fakestoreapi.com";
			
		Response response=	given()
			.when()
			.get("/products");
			Assert.assertEquals(response.getStatusCode(), 200);
			response.prettyPrint();
			
			String jsonResponse =response.getBody().asString();
			
			DocumentContext ctx =JsonPath.parse(jsonResponse);
			List<Integer> prices= ctx.read("$[*].price"); //$[?(@.price>50)].price
			System.out.println("all prices list"+prices);
			System.out.println(prices);
			
		 System.out.println("------------------------------------------");
		 
		 //id's
		List<Number> ids =ctx.read("$[*].id"); //$[?(@.price>50)].id
		System.out.println("all id's"+ids); 
		System.out.println(ids);
		
		System.out.println("================================================");
		
		
		//rating
		List<Double> rating=ctx.read("$[?(@.price>50)].rating");
		System.out.println("rating is "+rating);
		System.out.println(rating);
		
		//rating of rate
		List<Double> rate=ctx.read("$[?(@.price>50)].rating.rate");
		System.out.println("rating is "+rate);
		System.out.println(rate);
		
		//All rating values
		
		List<Double> ratee=ctx.read("$[*].rating.rate");
		System.out.println("rating is "+ratee);
		System.out.println(ratee);
		
		System.out.println("=================================================");
		
		//single product
		
		List<Double> singlee=ctx.read("$[*].rating.rate");
		System.out.println("rating is "+singlee);
		System.out.println(singlee);
		
		System.out.println("----------------------------------------------------------");
		
		//condition based json
		List<Double> Jewleryids=ctx.read("$[?(@.category === 'jewelery')].id");
		System.out.println("jewlery id is "+Jewleryids);
		System.out.println(Jewleryids);
		
		System.out.println("-------------------------------------------------");

		List<String> Jewlerytitle=ctx.read("$[?(@.category === 'jewelery')].title");
		System.out.println("jewlery id is "+Jewlerytitle);
		System.out.println(Jewlerytitle);
		
		System.out.println("=========================================================");
		
			//$[ ?((@.category === 'jewelery') || (@.category === 'electronics' ) ) ]
		List<String> Jewleryandelectronics=ctx.read("$[?(@.category === 'jewelery')].title");
		System.out.println("jewlery and electronics is "+Jewleryandelectronics);
		System.out.println(Jewleryandelectronics);
		
		System.out.println("==============================================================");
		
		//$[ ?((@.category === 'jewelery') && (@.price>50 ) ) ]
		
		
		List<String> Jewleryandprice=ctx.read("$[?(@.category === 'jewelery')].title");
		System.out.println("jewlery and electronics is "+Jewleryandprice);
		System.out.println(Jewleryandprice);
		
		System.out.println("==============================================================");
		
		//conatins and value /.*value.*/i
		//$[?(@.title =~ /.*Backpack.*/i)].id
		List<String> totalbackupids=ctx.read("$[?(@.category === 'jewelery')].title");
		System.out.println("jewlery and electronics is "+totalbackupids);
		System.out.println(totalbackupids);
		
		System.out.println("=========================================================================");
		//starts withid /.^value.*/i
		List<String> startswithid =ctx.read("$[?(@.title =~ /^Fjallraven.*/i)].id");
		System.out.println("totalstartswithids "+startswithid);
		System.out.println(startswithid);
		
		System.out.println("============================================================================");
		//endwithid /.*value$/i
		
		List<String> endswithid =ctx.read("$[?(@.title =~ /.*Laptops$/i)].id");
		System.out.println("totalstartswithids "+endswithid);
		System.out.println(endswithid);
		
		System.out.println("============================================================================]");
	}
	 

	@Test
	public void getAllproductutsusing_jsonpathquary() {
			
			RestAssured.baseURI = "https://fakestoreapi.com";
			
		Response response=	given()
			.when()
			.get("/products");
			Assert.assertEquals(response.getStatusCode(), 200);
			response.prettyPrint();
			
			String jsonResponse =response.getBody().asString();
			
			DocumentContext ctx = JsonPath.parse(jsonResponse);
			
			//singlevalu
			List<String> title = ctx.read("$[*].title");
			System.out.println("title of the value "+title);
			System.out.println(title);
			
			System.out.println("=====================================================");
			
			//2 attirubt values
			
			List<Map<String,Object>> titleandid = ctx.read("$[*].['title','id']");
			System.out.println("title of the value"+titleandid);
			System.out.println(titleandid);
			System.out.println(titleandid.size());
			
			for(Map<String,Object> e : titleandid) {
				
				int id =(Integer)e.get("id");
				String tit =(String)e.get("title");
				
				System.out.println("id is :"+id);
				System.out.println("title is :"+tit);
				
			}
			System.out.println("================================================");
			
			//3 attribute values
			List<Map<String,Object>> threevariables = ctx.read("$[*].['title','id','category']");
			System.out.println("title of the value"+titleandid);
			System.out.println(threevariables);
			System.out.println(threevariables.size());
			
			for(Map<String,Object> e1: threevariables) {
				
				int id =(Integer)e1.get("id");
				 String title1 =(String)e1.get("title");
				 String category =(String)e1.get("category");
				 
				 System.out.println("id is :"+id);
				 System.out.println("title is :"+title1);
				 System.out.println("category is :"+category);
				 
				 System.out.println("==============================================================================");
			}
	}
}
