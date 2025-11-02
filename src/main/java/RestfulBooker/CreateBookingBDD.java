package RestfulBooker;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class CreateBookingBDD {

	
	@Test
	public void createBookingAgain()
	{
		RestAssured
			.given()
				.baseUri("")
				.basePath("")
				.log()
				.all()
				.header("", "")
				.body("")
			.when()
				.post()
			.then()
				.statusCode(200)
				.statusLine("");
	}
}
