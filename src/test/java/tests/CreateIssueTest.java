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

public class CreateIssueTest extends BaseTest {

    private final IssueClient issueClient = new IssueClient();

    @ParameterizedTest(name = "Создание задачи: {0}")
    @CsvFileSource(
            resources = "/create-issue.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка создания задачи")
    public void createIssueTest(
            String summary,
            String description
    ) {

        String projectId = TestProperties.getProperty("project.id");

        CreateIssueRequest request = new CreateIssueRequest(
                summary,
                description,
                new ProjectRequest(projectId)
        );

        IssueResponse response = issueClient.createIssue(request)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(IssueResponse.class);

        assertAll(
                () -> assertNotNull(
                        response.getId(),
                        "ID задачи отсутствует"
                ),
                () -> assertNotNull(
                        response.getIdReadable(),
                        "Читаемый ID задачи отсутствует"
                ),
                () -> assertEquals(
                        summary,
                        response.getSummary(),
                        "Заголовок задачи не совпадает"
                ),
                () -> assertEquals(
                        description,
                        response.getDescription(),
                        "Описание задачи не совпадает"
                ),
                () -> assertNotNull(
                        response.getProject(),
                        "Проект задачи отсутствует"
                ),
                () -> assertEquals(
                        projectId,
                        response.getProject().getId(),
                        "ID проекта не совпадает"
                ),
                () -> assertEquals(
                        "Issue",
                        response.getType(),
                        "Тип сущности не совпадает"
                )
        );
    }
}