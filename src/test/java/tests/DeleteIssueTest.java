package tests;

import dto.IssueResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.*;

public class DeleteIssueTest extends BaseTest {

    @ParameterizedTest(name = "Удаление задачи: {0}")
    @CsvFileSource(
            resources = "/delete-issue.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка удаления задачи")
    public void deleteIssueTest(String summary, String description) {

        IssueResponse createdIssue = issueSteps.createIssue(summary, description);

        String issueId = createdIssue.getId();

        assertNotNull(issueId);

        IssueResponse receivedIssue = issueSteps.getIssue(issueId);

        assertAll(
                () -> assertEquals(issueId, receivedIssue.getId()),
                () -> assertEquals(summary, receivedIssue.getSummary()),
                () -> assertEquals(description, receivedIssue.getDescription())
        );

        issueSteps.deleteIssue(issueId);
        issueSteps.checkIssueStatusCode(issueId, 404);
    }
}