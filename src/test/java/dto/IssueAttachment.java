package dto;

public class IssueAttachment {
    private String id;
    private String name;
    private User author;
    private Long created;
    private Long size;
    private String url;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public User getAuthor() {
        return author;
    }

    public Long getCreated() {
        return created;
    }

    public Long getSize() {
        return size;
    }

    public String getUrl() {
        return url;
    }
}
