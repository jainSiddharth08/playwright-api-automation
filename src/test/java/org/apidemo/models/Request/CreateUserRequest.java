package org.apidemo.models.Request;

public class CreateUserRequest {
    public String name;
    public String job;

    //Constructor for easy object creation
    public CreateUserRequest(String name, String job) {
        this.name = name;
        this.job = job;
    }
}
