package tests;

import clients.IssueClient;
import dto.CreateIssueRequest;
import dto.ProjectRequest;
import dto.UpdateIssueRequest;
import dto.IssueResponse;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateIssueTest extends BaseTest {

    private final IssueClient issueClient = new IssueClient();

    @ParameterizedTest(name = "Редактирование задачи: {0}")
    @CsvFileSource(
            resources = "/update-issue.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка редактирования задачи")
    public void updateIssueTest(
            String summary,
            String description,
            String newSummary,
            String newDescription
    ) {

        String projectId = TestProperties.getProperty("project.id");

        CreateIssueRequest createRequest = new CreateIssueRequest(
                summary,
                description,
                new ProjectRequest(projectId)
        );

        IssueResponse createdIssue = issueClient.createIssue(createRequest)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);

        String issueId = createdIssue.getId();

        assertNotNull(issueId, "ID созданной задачи отсутствует");

        assertEquals(summary, createdIssue.getSummary());
        assertEquals(description, createdIssue.getDescription());

        UpdateIssueRequest updateRequest = new UpdateIssueRequest(
                newSummary,
                newDescription
        );

        IssueResponse updatedIssue = issueClient
                .updateIssue(issueId, updateRequest)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);

        assertAll(
                () -> assertEquals(
                        issueId,
                        updatedIssue.getId(),
                        "ID задачи изменился"
                ),
                () -> assertEquals(
                        newSummary,
                        updatedIssue.getSummary(),
                        "Заголовок не обновился"
                ),
                () -> assertEquals(
                        newDescription,
                        updatedIssue.getDescription(),
                        "Описание не обновилось"
                )
        );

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
                        "Читаемый ID задачи изменился"
                ),
                () -> assertEquals(
                        newSummary,
                        receivedIssue.getSummary(),
                        "Новый заголовок не сохранился"
                ),
                () -> assertEquals(
                        newDescription,
                        receivedIssue.getDescription(),
                        "Новое описание не сохранилось"
                ),
                () -> assertEquals(
                        projectId,
                        receivedIssue.getProject().getId(),
                        "Проект задачи изменился"
                )
        );
    }
}