package tests;

import dto.Issue;
import dto.Project;
import dto.User;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static helper.ApiHelper.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static tests.TestData.*;

public class IssueTest {

    private static User targetUser;
    private static Project project;

    @BeforeAll
    public static void setUp() {
        User user = createUser(getLogin(), getPassword(), getEmail());
        targetUser = waitForUserToAppear(user.getLogin(), 20);
        project = createProject(getProjectName(), getProjectName(), targetUser.getId());
    }

    @Test
    public void testCreateIssue() {
        Issue issue = createIssue("Test Issue Summary", "Test Description Issue", project.getId());
        assertNotNull(issue);
        assertEquals("Test Issue Summary", issue.getSummary());
        assertEquals(project.getName(), issue.getProject().getName());
    }

    @Test
    public void testUpdateIssue() {
        Issue issue = createIssue("Test Issue Summary", "Test Description Issue", project.getId());

        String updatedSummary = "Updated Test Issue Summary";
        String updatedDescription = "Updated Test Description Issue";
        Issue updatedIssueResponse = updateIssue(issue.getIdReadable(), updatedSummary, updatedDescription);

        Issue updatedIssue = getIssueById(updatedIssueResponse.getIdReadable());

        assertNotNull(updatedIssue);
        assertEquals(updatedSummary, updatedIssue.getSummary());
        assertEquals(updatedDescription, updatedIssue.getDescription());
    }

    @Test
    public void testDeleteIssue() {
        Issue issue = createIssue("Test Issue Summary", "Test Description Issue", project.getId());
        deleteIssue(issue.getIdReadable());

        Response response = getRequestSpec()
                .get("/issues/" + issue.getIdReadable())
                .then()
                .extract()
                .response();

        assertEquals(404, response.getStatusCode());
    }
}
