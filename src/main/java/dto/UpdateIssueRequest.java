package dto;

public class UpdateIssueRequest {

    private String summary;
    private String description;

    public UpdateIssueRequest(
            String summary,
            String description
    ) {
        this.summary = summary;
        this.description = description;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }
}