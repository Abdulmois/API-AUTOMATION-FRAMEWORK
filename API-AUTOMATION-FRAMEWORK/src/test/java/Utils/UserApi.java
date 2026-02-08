package Utils;

import Base.BaseTest;
import Constants.EndPoint;
import Payload.UpdateUserPayload;

import static io.restassured.RestAssured.*;

import java.io.File;

public class UserApi extends BaseTest {

    public int createUser() {

        File file = new File("src/test/resources/testdata/user.json");

        int id =
            given()
                .spec(request)
                .body(file)
            .when()
                .post(EndPoint.USERS)
            .then()
                .statusCode(200)
                .extract()
                .path("id");

        return id;
    }

    public void updateUser(int id, String name, String password) {

        UpdateUserPayload payload =
                new UpdateUserPayload(id, name, password);

        given()
            .spec(request)
            .pathParam("id", id)
            .body(payload)
        .when()
            .put(EndPoint.USER_BY_ID)
        .then()
            .statusCode(200);
    }

    public void deleteUser(int id) {

        given()
            .spec(request)
            .pathParam("id", id)
        .when()
            .delete(EndPoint.USER_BY_ID)
        .then()
            .statusCode(200);
    }
}






