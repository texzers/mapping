package com.mapping.mapping1to1.errorclass;

public class UserAlreadyExist extends RuntimeException{
    public UserAlreadyExist(String msg){
        super(msg);
    }
}
