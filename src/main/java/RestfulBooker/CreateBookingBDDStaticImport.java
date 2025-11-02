package RestfulBooker;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;

public class CreateBookingBDDStaticImport {

	
	@Test
	public void createBookingAgain()
	{
			given()
				.baseUri("")
				.basePath("")
				.log()
				.all()
				.header("", "")
				.body("")
			.when()
				.post()
			.then()
				.log()
				.all()
				.statusCode(200)
				.statusLine("");
	}
}
