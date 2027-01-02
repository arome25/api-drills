package com.example.job_postings.exceptions;

public class UserNotAuthorizedException extends RuntimeException{
    public UserNotAuthorizedException(String s) {
        super(s);
    }
}
