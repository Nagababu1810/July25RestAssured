package PetApiWithLombok;

import static io.restassured.RestAssured.given;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import PetApiWithLombok.Pet.Category;
import PetApiWithLombok.Pet.Category.CategoryBuilder;
import PetApiWithLombok.Pet.Tag;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
public class CreatePetApiTest {

	
	@Test
	public void CreateAPetTest() {
		
		
		RestAssured.baseURI = "https://petstore.swagger.io";
		
		Pet.Category category =new Pet.Category(101, "Dog");
		
		List<String> photourls = Arrays.asList("https://dog1.com","https:/dog2.com","https:/dog3.com");
		
		Pet.Tag tag1 =new Pet.Tag(201, "Red");
		Pet.Tag tag2= new Pet.Tag(202, "blue");
		Pet.Tag tag3 =new Pet.Tag(203, "black");
		
		List<Tag> tags =Arrays.asList(tag1,tag2,tag3);
		
		Pet pet = new Pet(1, "Tommy", "available", photourls, tags, category);
		
		given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
		.when()
		.post("/v2/pet")
		.then().log().all()
		.statusCode(200);
		
	}
	
	@Test
	public void CreateAPetwithAsserationTest() {
		
		
		
     RestAssured.baseURI = "https://petstore.swagger.io";
		
		Pet.Category category =new Pet.Category(101, "Dog");
		
		List<String> photourls = Arrays.asList("https://dog1.com","https:/dog2.com","https:/dog3.com");
		
		Pet.Tag tag1 =new Pet.Tag(201, "Red");
		Pet.Tag tag2= new Pet.Tag(202, "blue");
		Pet.Tag tag3 =new Pet.Tag(203, "black");
		
		List<Tag> tags =Arrays.asList(tag1,tag2,tag3);
		
		Pet pet = new Pet(101, "Tommy", "available", photourls, tags, category);
		
		Response response =given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
		.when()
		.post("/v2/pet");
		
		Assert.assertEquals(response.statusCode(),200);
		
		JsonPath js = response.jsonPath();
		
	
	//	for(int i=0; i<tags.size(); i++) {
	//		Assert.assertEquals(js.getInt("tags["+i+"].id"), pet.getTags().get(i).getId());
	//		Assert.assertEquals(js.getString("tags["+i+"].name"), pet.getTags().get(i).getName());

	//	}
		
		//jayway jsonpath lib - to fetch the data from complex json
		
		
		Assert.assertEquals(js.getInt("id"),pet.getId());
		Assert.assertEquals(js.getString("name"), pet.getName());
		Assert.assertEquals(js.getString("status"), pet.getStatus());
		
		//catagoery
		Assert.assertEquals(js.getInt("category.id"), category.getId());
		Assert.assertEquals(js.getString("category.name"), category.getName());
		
		Assert.assertEquals(js.getList("photourls"),pet.getPhotourls());
		
		Assert.assertEquals(js.getInt("tags[0].id"), pet.getTags().get(0).getId());
		Assert.assertEquals(js.getInt("tags[1].id"), pet.getTags().get(1).getId());
		Assert.assertEquals(js.getInt("tags[2].id"), pet.getTags().get(2).getId());
		
		
	}

	
	
	@Test
	public void CreateAPetTestwithBuilderpattern() {
		
		
		RestAssured.baseURI = "https://petstore.swagger.io";
		
		//Pet.Category category =new Pet.Category().CategoryBuilder();

	//	Pet.Category category = new Pet.Category.CategoryBuilder();
		
		
		List<String> photourls = Arrays.asList("https://dog1.com","https:/dog2.com","https:/dog3.com");
				
		
//		Pet.Category category =new Pet.Category(101, "Dog");
//		
//		List<String> photourls = Arrays.asList("https://dog1.com","https:/dog2.com","https:/dog3.com");
//		
		Pet.Tag tag1 =new Pet.Tag.TagBuilder()
				.id(201)
				.name("kumar")
				.build();
		
		
		Pet.Tag tag2= new Pet.Tag.TagBuilder()
				.id(202)
				.name("raju")
				.build();
				
				
		Pet.Tag tag3 =new Pet.Tag.TagBuilder()
		.id(203)
		.name("ravi")
		.build();
		
//		
		List<Tag> tags =Arrays.asList(tag1,tag2);
//		
		Pet pet = new Pet.PetBuilder()
				.id(501)
				.name("red")
				.status("active")
				.photourls(photourls)
				.tags(tags)
				//.category(category)
				.build();
//		
		given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
		.when()
		.post("/v2/pet")
		.then().log().all()
		.statusCode(200);
		
	}

	
}
