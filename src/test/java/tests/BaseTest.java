package tests;

import helpers.TestProperties;
import steps.IssueSteps;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertFalse;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class BaseTest {

    protected final IssueSteps issueSteps = new IssueSteps();

    @BeforeAll
    public static void setup() {

        assertFalse(
                TestProperties.getProperty("user.token").isBlank(),
                "Токен авторизации не должен быть пустым"
        );
    }

    @AfterEach
    public void cleanup() {

        issueSteps.cleanupCreatedIssues();
    }
}