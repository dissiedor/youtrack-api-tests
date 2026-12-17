package dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CommentResponse {

    private String id;
    private String text;
    private UserResponse author;

    @JsonProperty("$type")
    private String type;

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public UserResponse getAuthor() {
        return author;
    }

    public String getType() {
        return type;
    }
}