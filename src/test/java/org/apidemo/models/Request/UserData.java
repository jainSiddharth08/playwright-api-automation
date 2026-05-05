package org.apidemo.models.Request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserData {
    public int id;
    public String email;
    public String first_name;
    public String last_name;
    public String avatar;
}
