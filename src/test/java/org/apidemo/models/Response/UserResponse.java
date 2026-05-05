package org.apidemo.models.Response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.apidemo.models.Request.UserData;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserResponse {
    public UserData data;
}
