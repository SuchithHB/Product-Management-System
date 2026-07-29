package com.example.LibraryManagementSystem.GlobalExceptionHandler;

public class BookNotFoundException extends RuntimeException{
    public BookNotFoundException(String message) {
        super(message);
    }
}
