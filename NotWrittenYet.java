// NotWrittenYet.java: a request that reaches a TODO line gets the answer 501 Not Implemented, with that
// TODO in its body, so the check program can say which one it was. (Done.)
//
// @RestControllerAdvice makes its @ExceptionHandler methods work for every controller. When a method throws
// an UnsupportedOperationException, Spring calls notWritten for the answer, instead of answering
// 500 Internal Server Error.

package com.example.booklist;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class NotWrittenYet {
    @ExceptionHandler(UnsupportedOperationException.class)
    public ResponseEntity<Map<String, String>> notWritten(UnsupportedOperationException e) {
        String todo = String.valueOf(e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of("todo", todo));
    }
}
