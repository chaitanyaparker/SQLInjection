package com.college.sqlinjectiondemo.dto;

public class LoginResponse {

    private boolean success;
    private String message;
    private String executedQuery;

    public LoginResponse() {
    }

    public LoginResponse(boolean success, String message, String executedQuery) {
        this.success = success;
        this.message = message;
        this.executedQuery = executedQuery;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getExecutedQuery() {
        return executedQuery;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setExecutedQuery(String executedQuery) {
        this.executedQuery = executedQuery;
    }
}
