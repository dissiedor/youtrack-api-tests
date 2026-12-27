package steps;

import clients.CommentClient;
import dto.CommentRequest;
import dto.CommentResponse;

import java.util.List;

public class CommentSteps {

    private final CommentClient commentClient = new CommentClient();

    public CommentResponse createComment(String issueId, String text) {

        CommentRequest request = new CommentRequest(text);

        return commentClient.createComment(issueId, request)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .as(CommentResponse.class);
    }

    public List<CommentResponse> getComments(String issueId) {

        return commentClient.getComments(issueId)
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("", CommentResponse.class);
    }

    public void checkCreateCommentStatusCode(
            String issueId,
            String text,
            int statusCode
    ) {

        CommentRequest request = new CommentRequest(text);

        commentClient.createComment(issueId, request)
                .then()
                .log().ifValidationFails()
                .statusCode(statusCode);
    }
}