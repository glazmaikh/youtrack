package dto;

import com.fasterxml.jackson.annotation.JsonProperty;
//import lombok.Data;

//@Data
public class Project {
    private String id;
    private String name;
    private String shortName;
    private User leader;
    @JsonProperty("$type")
    private String type;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getShortName() {
        return shortName;
    }

    public User getLeader() {
        return leader;
    }

    public String getType() {
        return type;
    }
}
