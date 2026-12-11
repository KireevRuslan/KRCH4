package com.example.learningManagementSystem.dto.response;

public class GroupResponse extends BaseResponse {

    private String name;

    public GroupResponse() {
    }

    public GroupResponse(Long id, String name) {
        super(id);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}