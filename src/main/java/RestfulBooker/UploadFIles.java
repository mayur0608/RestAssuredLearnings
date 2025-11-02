package RestfulBooker;

import java.io.File;

import io.restassured.RestAssured;

public class UploadFIles {
	
	public static void main(String[] args) {
		
		System.out.println("sdfsd");
		RestAssured
		.given()
		.log()
		.all()
		.baseUri("https://api.cloudconvert.com/v2/import/upload")
		.auth()
		.oauth2("eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9.eyJhdWQiOiIxIiwianRpIjoiNzJhYzRmNGMyNmJiMjU4ZmM3OTU1NGJkM2ViZDNiNzJlN2ZjYzgxNDM4MTAxMDAyNWYwNWUzMmFjNTg4ZDc0MjVkNDRiNzEwMDM5YmU0ZTEiLCJpYXQiOiIxNjEyMDY0ODc4LjkxNjIwMSIsIm5iZiI6IjE2MTIwNjQ4NzguOTE2MjA0IiwiZXhwIjoiNDc2NzczODQ3OC44NzY5OTIiLCJzdWIiOiI0ODYwNzk4OSIsInNjb3BlcyI6WyJ1c2VyLndyaXRlIiwidXNlci5yZWFkIiwidGFzay5yZWFkIiwidGFzay53cml0ZSIsIndlYmhvb2sucmVhZCIsIndlYmhvb2sud3JpdGUiLCJwcmVzZXQucmVhZCIsInByZXNldC53cml0ZSJdfQ.Ldza-TRyKCdDEtpR-kYHnAWYvdpDNmb9TseKHtaW9VE9t7baZnbE-lACbU5NSyrI19ZQbW2fOGc1WrK_2rRfAJbc1_yAgiv6w_iuhsIdPf8A3VPDZU1WpyJ-8wroMyiT_ppFXcdDpfLm9CwyN2EeCqaocn_Hq7aq_1TsEvps29V1uHtwlZiCkQAsw4jKm0B25_vepAC7G0a2X_43tJQX_DV7vZmM6YwT-gcf6Ts720ZGreaF60TK18b57A1XlxxIkjr-_4fMqHedm0EWNLUO3zZ9RsKO9lsxfAKuhUh286bX_4agNJ91uN3Y8Fao8_gKyNeYgEGPLtF4PfprFUX2PKyWybs85w10kot1gxApQlGshl3aAAvMKrHrHlO20ywfrCLBu23QqltDyqUxS_Vptv203f4Dd-yBprKgHLRFTneAwOjTbhyoKWEw1g58DA5UqiI0LbOhEo8-xmeTrJ6nNSmCN3YL-inmcYmGqyzze08Wv24lK65UPm_J4JaC2n9AO-gX9m_UYuUYIAdr_bRAoXM8tDACc6lYjS0Nr0XUqJ3n2Sb8GnbO_npftkaC3Rd1JMWLAbc7YL_rOp4PjgWY45yS_MvDasEO0nh8UepfN25iccmrycYBgIotH7VTtp74E9JlDIaLkb1eH0In3HEN1mlVXw3xK4MKeA9unrTFw1Q")
		.multiPart(new File("C:\\Users\\aadit\\Downloads\\Dummy.png"))
		.post()
		.then()
		.log()
		.all();
		
		
//		RestAssured
//		.given()
//		.baseUri("")
//		.formParam("", "")
//		.formParam("", "")
//		.for
	}

}
