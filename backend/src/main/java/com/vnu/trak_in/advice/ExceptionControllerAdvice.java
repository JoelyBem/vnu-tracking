package com.vnu.trak_in.advice;

import com.vnu.trak_in.exception.DuplicateEntityException;
import com.vnu.trak_in.exception.EntityNotFoundException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * TODO add more data for each field on request error
 */
@RestControllerAdvice
public class ExceptionControllerAdvice {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Error> validationFailedHandler(MethodArgumentNotValidException e) {
        List<ObjectError> errors = e.getAllErrors();
        Error error = new Error(
                errors.stream().map(DefaultMessageSourceResolvable::getDefaultMessage).reduce("", (message, next) -> message + " " + next)
        );

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(DuplicateEntityException.class)
    public ResponseEntity<Error> duplicateEntityHandler(DuplicateEntityException e) {
        Error error = new Error(e.getMessage());

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(DateTimeParseException.class)
    public ResponseEntity<Error> badDateFormatException(DateTimeParseException e) {
        return ResponseEntity.badRequest().body(new Error("Date format should be yyyy-mm-dd."));
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Error> duplicateEntityHandler(EntityNotFoundException e) {
        Error error = new Error(e.getMessage());

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Void> wrongCredentials(AuthenticationException e) {
        return ResponseEntity.status(401).build();
    }
}
