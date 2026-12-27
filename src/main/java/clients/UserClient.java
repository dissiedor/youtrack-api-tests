package clients;

import endpoints.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import specifications.RequestSpecifications;

import static io.restassured.RestAssured.given;

public class UserClient {

    @Step("Отправить запрос на получение текущего пользователя")
    public Response getCurrentUser(String token) {

        return given()
                .spec(RequestSpecifications.baseSpec())
                .header("Authorization", "Bearer " + token)
                .queryParam("fields", "id,login,fullName")
                .when()
                .get(Endpoints.CURRENT_USER);
    }
}