package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class CreateIssueWithoutProjectTest extends BaseTest {

    @ParameterizedTest(name = "{1}")
    @CsvFileSource(
            resources = "/create-issue-without-project.csv",
            numLinesToSkip = 1,
            nullValues = "NULL"
    )
    @DisplayName("Проверка создания задачи без проекта")
    public void createIssueWithoutProjectTest(
            String summary,
            String description,
            boolean projectPresent,
            String projectId
    ) {

        issueSteps.checkCreateIssueStatusCode(
                summary,
                description,
                projectPresent,
                projectId,
                400
        );
    }
}