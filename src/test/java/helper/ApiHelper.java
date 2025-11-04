package helper;

import dto.Issue;
import dto.Project;
import dto.User;
import tests.TestBase;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

public class ApiHelper extends TestBase {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static User createUser(String login, String password, String email) {
        String requestBody = String.format(
                "{ \"login\": \"%s\", \"password\": \"%s\", \"email\": \"%s\" }",
                login, password, email);

        String response = getRequestSpec()
                .body(requestBody)
                .post("/hub/api/rest/users?fields=id,login,name,email")
                .asString();

        return objectMapper.readValue(response, User.class);
    }

    public static User createUser(String login, String password, String email, Boolean banned) {
        String requestBody = String.format(
                "{ \"login\": \"%s\", \"password\": \"%s\", \"email\": \"%s\", \"banned\": \"%s\" }",
                login, password, email, banned);

        String response = getRequestSpec()
                .body(requestBody)
                .post("/hub/api/rest/users?fields=id,login,name,email")
                .asString();

        return objectMapper.readValue(response, User.class);
    }

    public static User createUser(String login, String password, String email, Boolean banned, Boolean guest) {
        String requestBody = String.format(
                "{ \"login\": \"%s\", \"password\": \"%s\", \"email\": \"%s\", \"banned\": \"%s\", \"guest\": \"%s\" }",
                login, password, email, banned, guest);

        String response = getRequestSpec()
                .body(requestBody)
                .post("/hub/api/rest/users?fields=id,login,name,email")
                .asString();
        return objectMapper.readValue(response, User.class);
    }

    // почему то не возвращаются в респонсе параметры ?fields=idReadable,summary,description,project(name)
    // в постмане все ок с этим же запросом
    public static Issue createIssue(String summary, String description, String projectId) {
        String requestBody = String.format(
                "{ \"summary\": \"%s\", \"description\": \"%s\", \"project\": { \"id\": \"%s\" } }",
                summary, description, projectId
        );

        String response = getRequestSpec()
                .body(requestBody)
                .post("/api/issues?fields=idReadable,summary,description,project(name)")
                .asString();

        return objectMapper.readValue(response, Issue.class);
    }

    public static Issue updateIssue(String idReadable, String updatedSummary, String updatedDescription) {
        String requestBody = String.format(
                "{ \"summary\": \"%s\", \"description\": \"%s\" }",
                updatedSummary, updatedDescription
        );

        String response = getRequestSpec()
                .body(requestBody)
                .patch("/issues/" + idReadable + "?fields=idReadable,summary,description")
                .asString();

        return objectMapper.readValue(response, Issue.class);
    }

    public static Issue getIssueById(String idReadable) {
        String response = getRequestSpec()
                .get("/issues/" + idReadable + "?fields=idReadable,summary,description")
                .asString();

        return objectMapper.readValue(response, Issue.class);
    }

    public static void deleteIssue(String idReadable) {
        getRequestSpec()
                .delete("/issues/" + idReadable);
    }

    public static List<User> getUsers() {
        String response = getRequestSpec().get("/api/users?fields=id,login,name,email").asString();
        return objectMapper.readValue(response, new TypeReference<>() {
        });
    }

    public static List<User> getUserFromHub() {
        String response = getRequestSpec().get("/hub/api/rest/users?fields=id").asString();
        return objectMapper.readValue(response, new TypeReference<>(){});
    }

    public static User getUserFromHubByName(String name) {
        String response = getRequestSpec()
                .get("/hub/api/rest/users?fields=id,login,name,email&query=name:" + name)
                .asString();
        return objectMapper.readValue(response, User.class);
    }

    public static Project createProject(String name, String shortName, String leaderId) {
        String requestBody = String.format(
                "{ \"name\": \"%s\", \"shortName\": \"%s\", \"leader\": { \"id\": \"%s\" } }",
                name, shortName, leaderId);

        String response = getRequestSpec()
                .body(requestBody)
                .post("/api/admin/projects?fields=id,shortName,name,leader(id,login)")
                .asString();

        return objectMapper.readValue(response, Project.class);
    }

    public static User waitForUserToAppear(String login, int maxAttempts) {
      for (int i = 0; i < maxAttempts; i++) {
            List<User> users = getUsers();
            User found = users.stream()
                    .filter(u -> login.equals(u.getLogin()))
                    .findFirst()
                    .orElse(null);

            if (found != null) {
                return found;
            }

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Interrupted while waiting for user", e);
            }
        }
        throw new RuntimeException("User " + login + " not found after " + maxAttempts + " attempts");
    }

    public static void deleteUser(String successorUserId, String deleteUserId) {
        getRequestSpec()
                .delete("/hub/api/rest/users/" + deleteUserId + "?successor=" + successorUserId)
                .then()
                .statusCode(200);
    }
}