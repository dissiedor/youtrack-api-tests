package clients;

import dto.CommentRequest;
import endpoints.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import specifications.RequestSpecifications;

import static io.restassured.RestAssured.given;

public class CommentClient {

    private static final String COMMENT_FIELDS =
            "id,text,author(id,login)";

    @Step("Добавить комментарий к задаче {issueId}")
    public Response createComment(
            String issueId,
            CommentRequest request
    ) {

        return given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("fields", COMMENT_FIELDS)
                .pathParam("issueId", issueId)
                .body(request)
                .when()
                .post(Endpoints.COMMENTS);
    }

    @Step("Получить список комментариев задачи {issueId}")
    public Response getComments(String issueId) {

        return given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("fields", COMMENT_FIELDS)
                .pathParam("issueId", issueId)
                .when()
                .get(Endpoints.COMMENTS);
    }
}