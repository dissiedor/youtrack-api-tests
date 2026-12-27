package tests;

import dto.IssueResponse;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateIssueTest extends BaseTest {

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

        IssueResponse createdIssue = issueSteps.createIssue(summary, description);

        String issueId = createdIssue.getId();

        assertNotNull(issueId);
        assertEquals(summary, createdIssue.getSummary());
        assertEquals(description, createdIssue.getDescription());

        IssueResponse updatedIssue = issueSteps.updateIssue(
                issueId, newSummary, newDescription
        );

        assertAll(
                () -> assertEquals(issueId, updatedIssue.getId()),
                () -> assertEquals(newSummary, updatedIssue.getSummary()),
                () -> assertEquals(newDescription, updatedIssue.getDescription())
        );

        IssueResponse receivedIssue = issueSteps.getIssue(issueId);

        assertAll(
                () -> assertEquals(issueId, receivedIssue.getId()),
                () -> assertEquals(createdIssue.getIdReadable(), receivedIssue.getIdReadable()),
                () -> assertEquals(newSummary, receivedIssue.getSummary()),
                () -> assertEquals(newDescription, receivedIssue.getDescription()),
                () -> assertEquals(projectId, receivedIssue.getProject().getId())
        );
    }
}