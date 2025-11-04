package dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
//import lombok.Data;

import java.util.Set;

//@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private String id;
    private String login;
    private String name;
    private String email;
//    private Boolean banned;
//    private Boolean guest;
//    private Long creationTime;
//    private Long lastAccessTime;
//    private Set<String> aliases;
//    private String avatar;
//    private Set<String> customFields;
//    private String fromEmail;
//    private String iconUrl;
//    private Set<String> issues;
//    private User createdBy;
//    private User leader;
//    private String profile;
//    private Set<String> favoriteProjects;
//    private Set<String> projectRoles;
//    private Set<String> teams;
    @JsonProperty("$type")
    private String type;
//    private String userType;
//    private Set<String> vcsUserNames;


    public String getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getType() {
        return type;
    }
}
