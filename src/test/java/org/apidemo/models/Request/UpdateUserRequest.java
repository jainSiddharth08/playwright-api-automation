package org.apidemo.models.Request;

public class UpdateUserRequest {

    public String name;
    public String job;

    //PUT
    public UpdateUserRequest(String name, String job) {
        this.name = name;
        this.job = job;
    }

    //PATCH
    public UpdateUserRequest(String job) {
        this.job = job;
    }
}
