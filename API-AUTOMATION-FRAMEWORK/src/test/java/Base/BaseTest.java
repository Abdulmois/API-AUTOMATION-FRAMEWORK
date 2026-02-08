package Base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseTest {

    protected static RequestSpecification request;
    protected String token = "dummy-token";


    static {
        request = new RequestSpecBuilder()
                .setBaseUri("https://fakerestapi.azurewebsites.net/api/v1")
                .setContentType(ContentType.JSON)
                .build();
    }
}



