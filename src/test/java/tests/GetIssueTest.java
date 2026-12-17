package tests;

import clients.IssueClient;
import dto.CreateIssueRequest;
import dto.ProjectRequest;
import dto.IssueResponse;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class GetIssueTest extends BaseTest {

    private final IssueClient issueClient = new IssueClient();

    @ParameterizedTest(name = "Получение задачи: {0}")
    @CsvFileSource(
            resources = "/get-issue.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка получения задачи по ID")
    public void getIssueTest(
            String summary,
            String description
    ) {

        String projectId = TestProperties.getProperty("project.id");

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                description,
                new ProjectRequest(projectId)
        );

        IssueResponse createdIssue = issueClient.createIssue(request)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);

        String issueId = createdIssue.getId();

        assertNotNull(issueId, "ID созданной задачи отсутствует");

        IssueResponse receivedIssue = issueClient.getIssue(issueId)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);

        assertAll(
                () -> assertEquals(
                        issueId,
                        receivedIssue.getId(),
                        "ID задачи не совпадает"
                ),
                () -> assertEquals(
                        createdIssue.getIdReadable(),
                        receivedIssue.getIdReadable(),
                        "Читаемый ID задачи не совпадает"
                ),
                () -> assertEquals(
                        summary,
                        receivedIssue.getSummary(),
                        "Заголовок не совпадает"
                ),
                () -> assertEquals(
                        description,
                        receivedIssue.getDescription(),
                        "Описание не совпадает"
                ),
                () -> assertEquals(
                        projectId,
                        receivedIssue.getProject().getId(),
                        "ID проекта не совпадает"
                ),
                () -> assertEquals(
                        "Issue",
                        receivedIssue.getType(),
                        "Тип сущности не совпадает"
                )
        );
    }
}