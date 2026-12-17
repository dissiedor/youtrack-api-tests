package tests;

import clients.IssueClient;
import clients.CommentClient;
import dto.CreateIssueRequest;
import dto.ProjectRequest;
import dto.IssueResponse;
import dto.CommentRequest;
import dto.CommentResponse;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CommentTest extends BaseTest {

    private final IssueClient issueClient = new IssueClient();
    private final CommentClient commentClient = new CommentClient();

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

        String projectId = TestProperties.getProperty("project.id");
        String login = TestProperties.getProperty("user.login");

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

        CommentRequest commentRequest = new CommentRequest(comment);

        CommentResponse createdComment = commentClient
                .createComment(issueId, commentRequest)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(CommentResponse.class);

        String commentId = createdComment.getId();

        assertAll(
                () -> assertNotNull(
                        commentId,
                        "ID комментария отсутствует"
                ),
                () -> assertEquals(
                        comment,
                        createdComment.getText(),
                        "Текст комментария не совпадает"
                ),
                () -> assertEquals(
                        login,
                        createdComment.getAuthor().getLogin(),
                        "Автор комментария не совпадает"
                ),
                () -> assertEquals(
                        "IssueComment",
                        createdComment.getType(),
                        "Тип сущности не совпадает"
                )
        );

        List<CommentResponse> comments = commentClient
                .getComments(issueId)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("", CommentResponse.class);

        CommentResponse foundComment = comments.stream()
                .filter(item -> commentId.equals(item.getId()))
                .findFirst()
                .orElseThrow(() ->
                        new AssertionError("Комментарий не найден"));

        assertAll(
                () -> assertEquals(
                        comment,
                        foundComment.getText(),
                        "Текст комментария не сохранился"
                ),
                () -> assertEquals(
                        login,
                        foundComment.getAuthor().getLogin(),
                        "Автор комментария не совпадает"
                ),
                () -> assertEquals(
                        commentId,
                        foundComment.getId(),
                        "ID комментария не совпадает"
                )
        );
    }
}