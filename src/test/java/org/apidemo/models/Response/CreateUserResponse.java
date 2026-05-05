package org.apidemo.models.Response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.annotations.SerializedName;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateUserResponse {
    public String name;
    public String job;
    public String id;

    @SerializedName("createdAt")
    public String createdAt;
}
