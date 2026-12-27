package tests;

import dto.IssueResponse;
import dto.CommentResponse;
import helpers.TestProperties;
import steps.CommentSteps;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CommentTest extends BaseTest {

    private final CommentSteps commentSteps = new CommentSteps();

    @ParameterizedTest(name = "Добавление комментария: {2}")
    @CsvFileSource(
            resources = "/comments.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка добавления комментария к задаче")
    public void createCommentTest(
            String summary,
            String description,
            String comment
    ) {

        String login = TestProperties.getProperty("user.login");

        IssueResponse createdIssue = issueSteps.createIssue(summary, description);

        String issueId = createdIssue.getId();

        assertNotNull(issueId);

        CommentResponse createdComment = commentSteps.createComment(issueId, comment);

        String commentId = createdComment.getId();

        assertAll(
                () -> assertNotNull(commentId),
                () -> assertEquals(comment, createdComment.getText()),
                () -> assertEquals(login, createdComment.getAuthor().getLogin()),
                () -> assertEquals("IssueComment", createdComment.getType())
        );

        List<CommentResponse> comments = commentSteps.getComments(issueId);

        CommentResponse foundComment = comments.stream()
                .filter(item -> commentId.equals(item.getId()))
                .findFirst()
                .orElseThrow(() -> new AssertionError("Комментарий не найден"));

        assertAll(
                () -> assertEquals(comment, foundComment.getText()),
                () -> assertEquals(login, foundComment.getAuthor().getLogin()),
                () -> assertEquals(commentId, foundComment.getId())
        );
    }
}