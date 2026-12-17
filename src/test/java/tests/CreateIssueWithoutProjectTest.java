package tests;

import clients.IssueClient;
import dto.CreateIssueRequest;
import dto.ProjectRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class CreateIssueWithoutProjectTest extends BaseTest {

    private final IssueClient issueClient = new IssueClient();

    @ParameterizedTest(name = "{1}")
    @CsvFileSource(
            resources = "/create-issue-without-project.csv",
            numLinesToSkip = 1,
            nullValues = "NULL"
    )
    @DisplayName("Проверка создания задачи без проекта")
    public void createIssueWithoutProjectTest(
            String summary,
            String description,
            boolean projectPresent,
            String projectId
    ) {

        ProjectRequest project = projectPresent
                ? new ProjectRequest(projectId)
                : null;

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                description,
                project
        );

        issueClient.createIssue(request)
                .then()
                .log().ifValidationFails()
                .statusCode(400);
    }
}