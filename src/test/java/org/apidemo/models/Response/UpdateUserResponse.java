package org.apidemo.models.Response;

import com.google.gson.annotations.SerializedName;

public class UpdateUserResponse {

    public String name;
    public String job;
    @SerializedName("updatedAt")
    public String updatedAt;
}
