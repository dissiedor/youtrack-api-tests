package tests;

import steps.UserSteps;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class InvalidTokenTest extends BaseTest {

    private final UserSteps userSteps = new UserSteps();

    @ParameterizedTest(name = "Авторизация с токеном: {0}")
    @CsvFileSource(
            resources = "/invalid-token.csv",
            numLinesToSkip = 1
    )
    @DisplayName("Проверка авторизации с недействительным токеном")
    public void invalidTokenTest(String token) {

        userSteps.checkCurrentUserStatusCode(token, 401);
    }
}