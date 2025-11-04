package dto;

public class IssueLink {
    private String id;
    private String linkType;
    private Issue issue;

    public String getId() {
        return id;
    }

    public String getLinkType() {
        return linkType;
    }

    public Issue getIssue() {
        return issue;
    }
}
