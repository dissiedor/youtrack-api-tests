package tests;

import dto.IssueResponse;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class GetIssueTest extends BaseTest {

    @ParameterizedTest(name = "Получение задачи: {0}")
    @CsvFileSource(
            resources = "/get-issue.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка получения задачи по ID")
    public void getIssueTest(String summary, String description) {

        String projectId = TestProperties.getProperty("project.id");

        IssueResponse createdIssue = issueSteps.createIssue(summary, description);

        String issueId = createdIssue.getId();

        assertNotNull(issueId, "ID созданной задачи отсутствует");

        IssueResponse receivedIssue = issueSteps.getIssue(issueId);

        assertAll(
                () -> assertEquals(issueId, receivedIssue.getId(), "ID задачи не совпадает"),
                () -> assertEquals(createdIssue.getIdReadable(), receivedIssue.getIdReadable()),
                () -> assertEquals(summary, receivedIssue.getSummary()),
                () -> assertEquals(description, receivedIssue.getDescription()),
                () -> assertEquals(projectId, receivedIssue.getProject().getId()),
                () -> assertEquals("Issue", receivedIssue.getType())
        );
    }
}