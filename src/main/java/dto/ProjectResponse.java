package dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProjectResponse {

    private String id;

    @JsonProperty("$type")
    private String type;

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }
}