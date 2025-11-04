package dto;

import java.util.List;

public class Issue {
    private String id;
    private String idReadable;
    private String summary;
    private String description;
    private Project project;
    private User reporter;
    private Long created;
    private Long updated;
    private Long resolved;
    private List<IssueAttachment> attachments;
    private List<IssueComment> comments;
    private Integer commentsCount;
    private List<IssueCustomField> customFields;
    private Boolean isDraft;
    private List<IssueLink> links;
    private IssueLink parent;
    private List<IssueLink> subtasks;

    public String getId() {
        return id;
    }

    public String getIdReadable() {
        return idReadable;
    }

    public String getSummary() {
        return summary;
    }

    public String getDescription() {
        return description;
    }

    public Project getProject() {
        return project;
    }

    public User getReporter() {
        return reporter;
    }

    public Long getCreated() {
        return created;
    }

    public Long getUpdated() {
        return updated;
    }

    public Long getResolved() {
        return resolved;
    }

    public List<IssueAttachment> getAttachments() {
        return attachments;
    }

    public List<IssueComment> getComments() {
        return comments;
    }

    public Integer getCommentsCount() {
        return commentsCount;
    }

    public List<IssueCustomField> getCustomFields() {
        return customFields;
    }

    public Boolean getDraft() {
        return isDraft;
    }

    public List<IssueLink> getLinks() {
        return links;
    }

    public IssueLink getParent() {
        return parent;
    }

    public List<IssueLink> getSubtasks() {
        return subtasks;
    }
}
