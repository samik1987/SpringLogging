package com.example.SpringLogging.exception;

public class ErrorResponseDto {

    public String errorMsg;
    public String errorPath;
    public int errorCode;

    public ErrorResponseDto(String errorMsg, String errorPath, int errorCode) {
        this.errorMsg = errorMsg;
        this.errorPath = errorPath;
        this.errorCode = errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public String getErrorPath() {
        return errorPath;
    }

    public void setErrorPath(String errorPath) {
        this.errorPath = errorPath;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }
}
