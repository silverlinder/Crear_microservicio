package com.empresa.customer.adapters.in.rest.dto;

public class ErrorResponse {

    public String error;
    public String details;

    public ErrorResponse() {}

    public ErrorResponse(String error, String details) {
        this.error = error;
        this.details = details;
    }
}
