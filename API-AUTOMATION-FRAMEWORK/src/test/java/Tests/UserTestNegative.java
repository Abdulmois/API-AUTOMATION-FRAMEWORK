package Tests;

import org.testng.annotations.Test;

import Base.BaseTest;
import Constants.EndPoint;

import static io.restassured.RestAssured.*;

public class UserTestNegative extends BaseTest{
	
	@Test
	public void deleteInvalidUser() {

	    given()
	        .spec(request)
	        .pathParam("id", 99999)
	    .when()
	        .delete(EndPoint.USER_BY_ID)
	    .then()
	        .statusCode(200);
	}

}
