package clients;

import dto.CreateIssueRequest;
import dto.UpdateIssueRequest;
import endpoints.Endpoints;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import specifications.RequestSpecifications;

import static io.restassured.RestAssured.given;

public class IssueClient {

    private static final String ISSUE_FIELDS =
            "id,idReadable,summary,description,project(id)";

    @Step("Отправить запрос на создание задачи")
    public Response createIssue(CreateIssueRequest request) {

        return given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("fields", ISSUE_FIELDS)
                .body(request)
                .when()
                .post(Endpoints.ISSUES);
    }

    @Step("Получить задачу по ID: {issueId}")
    public Response getIssue(String issueId) {

        return given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("fields", ISSUE_FIELDS)
                .pathParam("issueId", issueId)
                .when()
                .get(Endpoints.ISSUE);
    }

    @Step("Обновить задачу с ID: {issueId}")
    public Response updateIssue(
            String issueId,
            UpdateIssueRequest request
    ) {

        return given()
                .spec(RequestSpecifications.authSpec())
                .queryParam("fields", ISSUE_FIELDS)
                .pathParam("issueId", issueId)
                .body(request)
                .when()
                .post(Endpoints.ISSUE);
    }

    @Step("Удалить задачу с ID: {issueId}")
    public Response deleteIssue(String issueId) {

        return given()
                .spec(RequestSpecifications.authSpec())
                .pathParam("issueId", issueId)
                .when()
                .delete(Endpoints.ISSUE);
    }
}