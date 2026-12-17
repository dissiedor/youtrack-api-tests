package tests;

import clients.IssueClient;
import dto.CreateIssueRequest;
import dto.ProjectRequest;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class CreateIssueWithoutSummaryTest extends BaseTest {

    private final IssueClient issueClient = new IssueClient();

    @ParameterizedTest(name = "Создание задачи: {1}")
    @CsvFileSource(
            resources = "/create-issue-without-summary.csv",
            numLinesToSkip = 1,
            nullValues = "NULL",
            ignoreLeadingAndTrailingWhitespace = false
    )
    @DisplayName("Проверка создания задачи без заголовка")
    public void createIssueWithoutSummaryTest(
            String summary,
            String description
    ) {

        String projectId = TestProperties.getProperty("project.id");

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                description,
                new ProjectRequest(projectId)
        );

        issueClient.createIssue(request)
                .then()
                .log().ifValidationFails()
                .statusCode(400);
    }
}