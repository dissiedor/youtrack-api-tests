package tests;

import dto.IssueResponse;
import steps.CommentSteps;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class EmptyCommentTest extends BaseTest {
    private final CommentSteps commentSteps = new CommentSteps();

    @ParameterizedTest(name = "{1}")
    @CsvFileSource(
            resources = "/empty-comment.csv",
            numLinesToSkip = 1,
            nullValues = "NULL"
    )
    @DisplayName("Проверка добавления пустого комментария")
    public void emptyCommentTest(
            String summary,
            String description,
            String comment
    ) {

        IssueResponse createdIssue = issueSteps.createIssue(summary, description);

        String issueId = createdIssue.getId();

        assertNotNull(issueId);

        commentSteps.checkCreateCommentStatusCode(issueId, comment, 400);
    }
}