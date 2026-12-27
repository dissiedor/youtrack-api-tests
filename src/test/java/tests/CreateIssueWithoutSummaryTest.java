package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class CreateIssueWithoutSummaryTest extends BaseTest {


    @ParameterizedTest(name = "Создание задачи: {1}")
    @CsvFileSource(
            resources = "/create-issue-without-summary.csv",
            numLinesToSkip = 1,
            nullValues = "NULL",
            ignoreLeadingAndTrailingWhitespace = false
    )
    @DisplayName("Проверка создания задачи без заголовка")
    public void createIssueWithoutSummaryTest(
            String summary,
            String description
    ) {

        issueSteps.checkCreateIssueStatusCode(summary, description, 400);
    }
}