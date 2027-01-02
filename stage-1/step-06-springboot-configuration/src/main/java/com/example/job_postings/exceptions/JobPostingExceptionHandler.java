package com.example.job_postings.exceptions;

import jakarta.validation.constraints.Max;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class JobPostingExceptionHandler extends ResponseEntityExceptionHandler {

    Logger logger = LoggerFactory.getLogger(JobPostingExceptionHandler.class);

    // 400 - bad request
    // User to override thrown exception from @valid
    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        ProblemDetail problemDetail = ex.getBody();
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(err -> {
            errors.put(err.getField(), err.getDefaultMessage());
        });
        problemDetail.setProperty("errors", errors);
        return super.handleMethodArgumentNotValid(ex, headers, status, request);
    }

    @ExceptionHandler(ClosingDateTooFarException.class)
    public ProblemDetail handleClosingDateTooFarException(ClosingDateTooFarException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    // 401 - unauthorized
    @ExceptionHandler(UserNotAuthorized.class)
    public ProblemDetail handleUserNotAuthorized(UserNotAuthorized ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, ex.getMessage());
    }

    // 404 - not found
    @ExceptionHandler(JobPostingNotFoundException.class)
    public ProblemDetail handleJobPostingNotFound(JobPostingNotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    // 500 - internal server error
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleDefaultException(Exception ex) {
        logger.error("An issue has occurred: {}", String.valueOf(ex));
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "An error has occurred. Please try again.");
    }
}
