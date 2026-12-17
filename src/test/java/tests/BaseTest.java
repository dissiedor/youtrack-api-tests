package tests;

import helpers.TestProperties;
import org.junit.jupiter.api.BeforeAll;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class BaseTest {

    @BeforeAll
    public static void setup() {
        assertFalse(
                TestProperties.getProperty("user.token").isBlank(),
                "Токен авторизации не должен быть пустым"
        );
    }
}