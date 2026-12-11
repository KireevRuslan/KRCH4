package com.example.learningManagementSystem.dto.response;

public abstract class BaseResponse {

    private Long id;

    public BaseResponse() {
    }

    public BaseResponse(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}