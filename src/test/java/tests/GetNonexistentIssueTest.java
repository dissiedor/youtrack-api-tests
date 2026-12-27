package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class GetNonexistentIssueTest extends BaseTest {

    @ParameterizedTest(name = "Получение несуществующей задачи: {0}")
    @CsvFileSource(
            resources = "/get-nonexistent-issue.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка получения несуществующей задачи")
    public void getNonexistentIssueTest(String issueId) {

        issueSteps.checkIssueStatusCode(issueId, 404);
    }
}