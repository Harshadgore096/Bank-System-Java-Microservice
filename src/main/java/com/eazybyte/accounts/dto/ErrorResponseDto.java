package com.eazybyte.accounts.dto;

import org.springframework.http.HttpStatus;

import lombok.Data;

 @Data
public class ErrorResponseDto {

    private String apiPath;
    private HttpStatus errorCode;
    private String erorrMessage;
    private String errorTime;

    public ErrorResponseDto() {
    }

    public ErrorResponseDto(String apiPath, HttpStatus errorCode, String erorrMessage, String errorTime) {
        this.apiPath = apiPath;
        this.errorCode = errorCode;
        this.erorrMessage = erorrMessage;
        this.errorTime = errorTime;
    }

    public String getApiPath() {
        return apiPath;
    }

    public void setApiPath(String apiPath) {
        this.apiPath = apiPath;
    }

    public HttpStatus getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(HttpStatus errorCode) {
        this.errorCode = errorCode;
    }

    public String getErorrMessage() {
        return erorrMessage;
    }

    public void setErorrMessage(String erorrMessage) {
        this.erorrMessage = erorrMessage;
    }

    public String getErrorTime() {
        return errorTime;
    }

    public void setErrorTime(String errorTime) {
        this.errorTime = errorTime;
    }
}
