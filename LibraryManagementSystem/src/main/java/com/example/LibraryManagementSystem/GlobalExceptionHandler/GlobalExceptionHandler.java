package com.example.LibraryManagementSystem.GlobalExceptionHandler;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AuthorNotFoundException.class)
    public String handleAuthorNotFound(AuthorNotFoundException ex){
        return ex.getMessage();
    }
    @ExceptionHandler(BookNotFoundException.class)
    public String handleBookNotFound(BookNotFoundException ex){
        return ex.getMessage();
    }
    @ExceptionHandler
    public String handleBorrowRecordNotFound(BorrowRecordNotFound ex){
        return ex.getMessage();
    }
}

