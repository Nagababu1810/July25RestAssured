package CertificateHandling;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class SSLCertificateTest {

	
	@Test
	public void SSLTest() {
		
		RestAssured.given().log().all()
		.relaxedHTTPSValidation()
		.when()
		.get("https://untrusted-root.badssl.com/")
		.then()
		.statusCode(200);
		
		
		
	}
	
//public void sslHandleWithConfigTest() {
//		
//	RestAssure
//	
//		RestAssured.given().log().all()
//		.when()
//		.get("https://untrusted-root.badssl.com/")
//		.then()
//		.statusCode(200);
//		
//		
//		
//	}
	
	
}
