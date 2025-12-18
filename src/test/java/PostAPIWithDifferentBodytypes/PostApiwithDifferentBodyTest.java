package PostAPIWithDifferentBodytypes;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

public class PostApiwithDifferentBodyTest {

	@Test()
	public void BodywithTextTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String paylode ="HI, This is my first test";
		given().log().all()
		.contentType(ContentType.TEXT)
		.body(paylode)
		.when().log().all()
		.post("post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywithJavaScriptiTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String paylode ="const name = \"Alice\"; // Declares a constant variable 'name' and assigns it a string value.\r\n"
				+ "let age = 30; // Declares a variable 'age' that can be reassigned, and assigns it a number.\r\n"
				+ "\r\n"
				+ "console.log(`Name: ${name}, Age: ${age}`); // Uses template literals for string interpolation.\r\n"
				+ "\r\n"
				+ "age = 31; // Reassigns the value of 'age'.\r\n"
				+ "console.log(`Updated Age: ${age}`);";
		given().log().all()
		.contentType(ContentType.TEXT)
		.body(paylode)
		.when().log().all()
		.post("post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}


	@Test()
	public void BodywithJavaScriptiTest1() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String paylode ="<script>\n"
				+ "    function myFunction() {\n"
				+ "        document.getElementById(\"demo\").innerHTML = \"Paragraph changed.\"\n"
				+ "    }\n"
				+ "</script>";
		given().log().all()
		.contentType("application/javascript;charset=utf-8")
		.body(paylode)
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywithHtmlTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String paylode ="<!DOCTYPE html>\r\n"
				+ "<html>\r\n"
				+ "<body>\r\n"
				+ "\r\n"
				+ "<h1>My First Heading</h1>\r\n"
				+ "\r\n"
				+ "<p>My first paragraph.</p>\r\n"
				+ "\r\n"
				+ "</body>\r\n"
				+ "</html>";
		given().log().all()
		.contentType(ContentType.HTML)
		.body(paylode)
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywithJsonTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String paylode ="{\r\n"
				+ "	color: \"red\",\r\n"
				+ "	value: \"#f00\"\r\n"
				+ "}";
		given().log().all()
		//.contentType(ContentType.JSON)
		.contentType("application/json;charset=utf-8")
		.body(paylode)
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywithXMLTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		String paylode ="<dependency>\r\n"
				+ "    <groupId>io.rest-assured</groupId>\r\n"
				+ "    <artifactId>rest-assured</artifactId>\r\n"
				+ "    <version>5.5.6</version>\r\n"
				+ "</dependency>";
		given().log().all()
		.contentType("application/xml;charset=utf-8")
		.body(paylode)
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywithformDataWithMultipleTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		given().log().all()
		.contentType(ContentType.MULTIPART)
		.multiPart("name","naga")
		.multiPart("resume",new File("C:\\Users\\Naga Babu\\Downloads\\Nagababu_biodata.pdf"))
		//.multiPart("profile pic", new File("C:\\Users\\Naga Babu\\Downloads\\New Doc 12-26-2024 17.58_1.jpg"))
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywitSinglePdfFileTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		given().log().all()
		.contentType("application/pdf")
		.body(new File("C:\\Users\\Naga Babu\\Downloads\\Manojkumar_ETL Tester_5 Years_Infosys.pdf"))
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywitSinglecsvFileTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		given().log().all()
		.contentType("text/csv")
		.body(new File("C:\\Users\\Naga Babu\\Downloads\\google-2023-4-2-12-58-55.csv"))
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	@Test()
	public void BodywitSinglecxlsFileTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		given().log().all()
		.contentType("application/vnd.ms-excel")
		.body(new File("C:\\Users\\Naga Babu\\Downloads\\20451827_ITProjection_2025-2026 (1).xls"))
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	@Test()
	public void BodywitSinglecImageFileTest() {
		
		RestAssured.baseURI = "https://postman-echo.com";
		
		given().log().all()
		.contentType("image/jpeg")
		.body(new File("C:\\Users\\Naga Babu\\Downloads\\bio.jpeg"))
		.when().log().all()
		.post("/post")
		.then().log().all()
		.assertThat().statusCode(200)
		.and().statusLine("HTTP/1.1 200 OK");
		
		
	}
	
	
	
}
