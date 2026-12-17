package dto;

public class CreateIssueRequest {

    private String summary;
    private String description;
    private ProjectRequest project;

    public CreateIssueRequest(
            String summary,
            String description,
            ProjectRequest project
    ) {
        this.summary = summary;
        this.description = description;
        this.project = project;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public ProjectRequest getProject() {
        return project;
    }
}