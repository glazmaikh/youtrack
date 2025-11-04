package tests;

import com.github.javafaker.Faker;

public class TestData {
    private static final Faker faker = new Faker();
    private static final String login = faker.name().username();
    private static final String password = faker.internet().password(8,12);
    private static final String email = faker.internet().emailAddress();
    private static final String projectName = faker.name().firstName();

    public static String getLogin() {
        return login;
    }

    public static String getPassword() {
        return password;
    }

    public static String getEmail() {
        return email;
    }

    public static String getProjectName() {
        return projectName;
    }
}
