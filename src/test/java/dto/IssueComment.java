package dto;

public class IssueComment {
    private String id;
    private String text;
    private User author;
    private Long created;
    private Boolean deleted;

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public User getAuthor() {
        return author;
    }

    public Long getCreated() {
        return created;
    }

    public Boolean getDeleted() {
        return deleted;
    }
}
