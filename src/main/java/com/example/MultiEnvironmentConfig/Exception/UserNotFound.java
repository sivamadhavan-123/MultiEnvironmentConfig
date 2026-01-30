package com.example.MultiEnvironmentConfig.Exception;

public class UserNotFound extends RuntimeException{
    public  UserNotFound(String message){
        super(message);
    }
}
