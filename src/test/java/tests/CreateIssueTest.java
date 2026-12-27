package tests;

import dto.IssueResponse;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class CreateIssueTest extends BaseTest {

    @ParameterizedTest(name = "Создание задачи: {0}")
    @CsvFileSource(
            resources = "/create-issue.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка создания задачи")
    public void createIssueTest(String summary, String description) {

        String projectId = TestProperties.getProperty("project.id");

        IssueResponse response = issueSteps.createIssue(summary, description);

        assertAll(
                () -> assertNotNull(response.getId(), "ID задачи отсутствует"),
                () -> assertNotNull(response.getIdReadable(), "Читаемый ID отсутствует"),
                () -> assertEquals(summary, response.getSummary(), "Заголовок не совпадает"),
                () -> assertEquals(description, response.getDescription(), "Описание не совпадает"),
                () -> assertNotNull(response.getProject(), "Проект отсутствует"),
                () -> assertEquals(projectId, response.getProject().getId(), "ID проекта не совпадает"),
                () -> assertEquals("Issue", response.getType(), "Тип сущности не совпадает")
        );
    }
}