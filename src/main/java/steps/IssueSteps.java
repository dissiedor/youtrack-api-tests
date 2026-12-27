package steps;

import clients.IssueClient;
import dto.CreateIssueRequest;
import dto.IssueResponse;
import dto.ProjectRequest;
import helpers.TestProperties;
import dto.UpdateIssueRequest;
import io.restassured.response.Response;
import java.util.Set;
import java.util.HashSet;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class IssueSteps {

    private final IssueClient issueClient = new IssueClient();

    private final Set<String> createdIssueIds = new HashSet<>();

    public IssueResponse createIssue(String summary, String description) {

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                description,
                new ProjectRequest(TestProperties.getProperty("project.id"))
        );

        return createAndTrackIssue(request)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);
    }

    public IssueResponse getIssue(String issueId) {

        return issueClient.getIssue(issueId)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);
    }
    public IssueResponse updateIssue(
            String issueId,
            String summary,
            String description
    ) {

        UpdateIssueRequest request = new UpdateIssueRequest(summary, description);

        return issueClient.updateIssue(issueId, request)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);
    }

    public void deleteIssue(String issueId) {

        issueClient.deleteIssue(issueId)
                .then()
                .log().ifValidationFails()
                .statusCode(200);

        createdIssueIds.remove(issueId);
    }
    public void checkIssueStatusCode(String issueId, int statusCode) {

        issueClient.getIssue(issueId)
                .then()
                .log().ifValidationFails()
                .statusCode(statusCode);
    }

    public void checkCreateIssueStatusCode(
            String summary,
            String description,
            int statusCode
    ) {

        checkCreateIssueStatusCode(
                summary,
                description,
                true,
                TestProperties.getProperty("project.id"),
                statusCode
        );
    }

    public void checkCreateIssueStatusCode(
            String summary,
            String description,
            boolean projectPresent,
            String projectId,
            int statusCode
    ) {

        ProjectRequest project = projectPresent
                ? new ProjectRequest(projectId)
                : null;

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                description,
                project
        );

        createAndTrackIssue(request)
                .then()
                .log().ifValidationFails()
                .statusCode(statusCode);
    }

    private Response createAndTrackIssue(CreateIssueRequest request) {

        Response response = issueClient.createIssue(request);

        if (response.statusCode() >= 200 && response.statusCode() < 300) {

            String issueId = response.jsonPath().getString("id");

            if (issueId != null && !issueId.isBlank()) {
                createdIssueIds.add(issueId);
            }
        }

        return response;
    }

    public void cleanupCreatedIssues() {

        for (String issueId : createdIssueIds) {

            issueClient.deleteIssue(issueId)
                    .then()
                    .log().ifValidationFails()
                    .statusCode(anyOf(is(200), is(404)));
        }

        createdIssueIds.clear();
    }
}