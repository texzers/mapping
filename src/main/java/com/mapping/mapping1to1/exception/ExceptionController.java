package com.mapping.mapping1to1.exception;

import com.mapping.mapping1to1.errorclass.StudentNotFound;
import com.mapping.mapping1to1.errorclass.UserAlreadyExist;
import com.mapping.mapping1to1.pojo.Error;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler(UserAlreadyExist.class)
    public ResponseEntity<Object> userAlreadyExist(UserAlreadyExist userAlreadyExist){
        Error er = new Error(userAlreadyExist.getMessage(),401,System.currentTimeMillis());

        return ResponseEntity.status(401).body(er);
    }

    @ExceptionHandler(StudentNotFound.class)
    public ResponseEntity<Object> studnetNotFound(StudentNotFound studentNotFound){
        Error er = new Error(studentNotFound.getMessage(),404,System.currentTimeMillis());
        return ResponseEntity.status(404).body(er);
    }
}
