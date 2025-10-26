package com.mapping.mapping1to1.errorclass;

public class StudentNotFound extends RuntimeException{
    public StudentNotFound(String msg){
        super(msg);
    }
}
