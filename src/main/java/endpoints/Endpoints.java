package endpoints;

public final class Endpoints {

    private Endpoints() {
    }

    public static final String ISSUES = "/issues";
    public static final String ISSUE = "/issues/{issueId}";
    public static final String COMMENTS = "/issues/{issueId}/comments";
    public static final String CURRENT_USER = "/users/me";
}
