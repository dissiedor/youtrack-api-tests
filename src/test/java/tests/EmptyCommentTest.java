package tests;

import clients.IssueClient;
import clients.CommentClient;
import dto.CreateIssueRequest;
import dto.ProjectRequest;
import dto.IssueResponse;
import dto.CommentRequest;
import helpers.TestProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class EmptyCommentTest extends BaseTest {

    private final IssueClient issueClient = new IssueClient();
    private final CommentClient commentClient = new CommentClient();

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

        CommentRequest commentRequest = new CommentRequest(comment);

        commentClient.createComment(issueId, commentRequest)
                .then()
                .log().ifValidationFails()
                .statusCode(400);
    }
}