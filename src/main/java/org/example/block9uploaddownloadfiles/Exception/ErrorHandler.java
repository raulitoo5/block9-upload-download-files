package org.example.block9uploaddownloadfiles.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(StorageFileNotFound.class)
    public ResponseEntity<?> handleStorageFileNotFound(StorageFileNotFound e){
        return ResponseEntity.notFound().build();
    }
}
