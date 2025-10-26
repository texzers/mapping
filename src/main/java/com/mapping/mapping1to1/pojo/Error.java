package com.mapping.mapping1to1.pojo;

public class Error {
    private String msg;
    private int statusCode;
    private double time;

    public Error() {
    }

    public Error(String msg, int statusCode, double time) {
        this.msg = msg;
        this.statusCode = statusCode;
        this.time = time;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }
}
