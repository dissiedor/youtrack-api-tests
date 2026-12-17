package dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class IssueResponse {

    private String id;
    private String idReadable;
    private String summary;
    private String description;
    private ProjectResponse project;

    @JsonProperty("$type")
    private String type;

    public String getId() {
        return id;
    }

    public String getIdReadable() {
        return idReadable;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public ProjectResponse getProject() {
        return project;
    }

    public String getType() {
        return type;
    }
}