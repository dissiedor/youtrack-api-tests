package dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserResponse {

    private String id;
    private String login;

    @JsonProperty("$type")
    private String type;

    public String getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getType() {
        return type;
    }
}