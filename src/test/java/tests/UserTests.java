package tests;

import com.github.javafaker.Faker;
import dto.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static helper.ApiHelper.*;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static tests.TestData.*;

public class UserTests {
    //параметерайзд тест на валидное создание пользователя
    // тест на невалидные параметры для создания пользователя
    // тест создание пользователя гость

    @ParameterizedTest(name = "Create valid simple user: {0}")
    @CsvFileSource(resources = {"test-data-for-users.csv"}, numLinesToSkip = 1)
    void createValidSimpleUserTest(String login, String password, String email) {
        User user = waitForUserToAppear(createUser(login, password, email).getLogin(), 20);

        assertNotNull(user.getId(), "User was not created");
        assertEquals("User", user.getType(), "User type does not match");
        assertEquals(login, user.getName(), "User name does not match");
    }

    @ParameterizedTest(name = "Try to create user with invalid params: {0}")
    @CsvFileSource(resources = {"test-data-invalid-for-users.csv"}, numLinesToSkip = 1)
    void tryToCreateUserWithInvalidParamsTest(String login, String password, String email) {
        String requestBody = String.format(
                "{ \"login\": \"%s\", \"password\": \"%s\", \"email\": \"%s\" }",
                login, password, email);

        getRequestSpec()
                .body(requestBody)
                .post("/api/users?fields=id,login,name,email")
                .then()
                .statusCode(400)
                .body("error_description", equalTo(
                        "&lt;no user&gt; is not a valid user login."
                )
        );
    }

    @Test
    void tryToCreateUserWithNullParamsTest() {
        String requestBody = String.format(
                "{ \"login\": \"%s\", \"password\": \"%s\", \"email\": \"%s\" }",
                null, null, null);

        getRequestSpec()
                .body(requestBody)
                .post("/api/users?fields=id,login,name,email")
                .then()
                .statusCode(400)
                .body("error_description", equalTo(
                                "&lt;no user&gt; is not a valid user login."
                        )
                );
    }

    //Банится, но не делается guest
    @Test
    void createBannedGuest() {
        User user = waitForUserToAppear(createUser(
                getLogin(),
                getPassword(),
                getEmail(),
                true,
                true
        ).getLogin(), 20);

        assertNotNull(user.getId(), "User was not created");
        assertEquals("User", user.getType(), "User type does not match");
        assertEquals(getLogin(), user.getName(), "User name does not match");
    }
}
