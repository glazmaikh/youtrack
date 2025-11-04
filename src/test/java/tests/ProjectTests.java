package tests;

import dto.Project;
import dto.User;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;

import static helper.ApiHelper.*;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static tests.TestBase.getRequestSpec;
import static tests.TestData.*;
import static tests.TestData.getProjectName;

public class ProjectTests {

    private static User targetUserLogin;

    @BeforeAll
    public static void setUp() {
        targetUserLogin = waitForUserToAppear(createUser(getLogin(), getPassword(), getEmail()).getLogin(), 20);
    }

//    @AfterAll
//    public static void down() {
//        deleteUser(
//                getUserFromHub().get(0).getId(),
//                getUserFromHubByName(targetUser.getName()).getId()
//        );
//    }

    //метод удаления проектов не реализован statusCode 405

    @ParameterizedTest(name = "Create valid simple project: {0}")
    @CsvFileSource(resources = {"test-data-for-project.csv"}, numLinesToSkip = 1)
    void createValidSimpleProjectTest(String projectName, String projectShortName) {
        Project project = createProject(projectName, projectShortName, targetUserLogin.getId());

        assertNotNull(project.getId(), "Project was not created");
        assertEquals("Project", project.getType(), "Project type does not match");
        assertEquals(projectName, project.getName(), "Project name does not match");
    }

    //Баг текста описания: Появляется ошибка Forbidden characters in project ID когда указываешь невалдиный шортнейм
    //Баг: Допустимы только пробелы.
    //Баг: Создается проект с названием "<", если указать перед символом пробел
    @ParameterizedTest(name = "Try to create project with invalid params: {0}")
    @CsvFileSource(resources = {"test-data-invalid-for-project.csv"}, numLinesToSkip = 1)
    void tryToCreateProjectWithInvalidParamsTest(String projectName, String projectShortName) {
        String requestBody = String.format(
                "{ \"name\": \"%s\", \"shortName\": \"%s\", \"leader\": { \"id\": \"%s\" } }",
                projectName, projectShortName, targetUserLogin.getId());

        getRequestSpec()
                .body(requestBody)
                .post("/api/admin/projects?fields=id,shortName,name,leader(id,login)")
                .then()
                .statusCode(400)
                .body("error_description", equalTo(
                        "Forbidden characters in project ID. Only latin letters, digits and underscore are allowed"
                        )
                );
    }

    //Баг: необработанный текст описания ошибки
    @ParameterizedTest(name = "Try to create project with invalid params: {0}")
    @ValueSource(strings = {"!-!", "ad-afaf"})
    void tryToCreateProjectWithInvalidLeaderIdTest(String leaderId) {
        String requestBody = String.format(
                "{ \"name\": \"%s\", \"shortName\": \"%s\", \"leader\": { \"id\": \"%s\" } }",
                getProjectName(), getProjectName(), leaderId);

        getRequestSpec()
                .body(requestBody)
                .post("/api/admin/projects?fields=id,shortName,name,leader(id,login)")
                .then()
                .statusCode(400)
                .body("error_description", equalTo(
                        "For input string: \"" + leaderId.replaceAll("^(.*?)-.*$", "$1") + "\"")
                );
    }

    @Test
    void tryToCreateProjectWithNotExistingLeaderIdTest() {
        String requestBody = String.format(
                "{ \"name\": \"%s\", \"shortName\": \"%s\", \"leader\": { \"id\": \"%s\" } }",
                getProjectName(), getProjectName(), "999999-999999");

        getRequestSpec()
                .body(requestBody)
                .post("/api/admin/projects?fields=id,shortName,name,leader(id,login)")
                .then()
                .statusCode(400)
                .body("error_description", equalTo(
                                "An User-type entity with the specified ID (999999-999999) was not found"
                        )
                );
    }

    @Test
    void tryToCreateProjectWithAdminBannedUserTest() {
        String login = getLogin();

        User bannedUserLogin = createUser(login, getPassword(), getEmail(), true);
        User targetBannedUser = waitForUserToAppear(bannedUserLogin.getLogin(), 20);

        String projectName = getProjectName() + "313131313";
        String projectShortName = getProjectName() + "313131313";

        Project project = createProject(projectName, projectShortName, targetBannedUser.getId());

        assertNotNull(project.getId(), "Project was not created");
        assertEquals("Project", project.getType(), "Project type does not match");
        assertEquals(projectName, project.getName(), "Project name does not match");
    }
}