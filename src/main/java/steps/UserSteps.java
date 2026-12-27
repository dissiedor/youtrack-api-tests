package steps;

import clients.UserClient;

public class UserSteps {

    private final UserClient userClient = new UserClient();

    public void checkCurrentUserStatusCode(String token, int statusCode) {

        userClient.getCurrentUser(token)
                .then()
                .log().ifValidationFails()
                .statusCode(statusCode);
    }
}