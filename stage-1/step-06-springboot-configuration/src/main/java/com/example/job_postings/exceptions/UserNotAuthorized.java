package com.example.job_postings.exceptions;

public class UserNotAuthorized extends RuntimeException{
    public UserNotAuthorized(String s) {
        super(s);
    }
}
