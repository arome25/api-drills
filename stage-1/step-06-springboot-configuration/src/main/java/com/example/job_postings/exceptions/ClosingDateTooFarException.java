package com.example.job_postings.exceptions;

public class ClosingDateTooFarException extends RuntimeException{
    public ClosingDateTooFarException(String s) {
        super(s);
    }
}
