package com.levelup.level_up_backend.exception;

public class ResourceNotFoundException extends RuntimeException{
     public ResourceNotFoundException(String message){
         super(message);
     }
}
