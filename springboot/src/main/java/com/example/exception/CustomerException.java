package com.example.exception;

public class CustomerException extends RuntimeException {
    private String msg;
    private String code;

    public CustomerException(String msg) {
        this.msg = msg;
        this.code = "500";
    }
    public CustomerException(String code, String msg) {
        this.msg = msg;
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
