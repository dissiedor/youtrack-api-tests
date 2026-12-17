package specifications;

import helpers.TestProperties;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecifications {

    public static RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(TestProperties.getProperty("base.url"))
                .setBasePath(TestProperties.getProperty("api.path"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }

    public static RequestSpecification authSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(baseSpec())
                .addHeader(
                        "Authorization",
                        "Bearer " + TestProperties.getProperty("user.token")
                )
                .build();
    }
}