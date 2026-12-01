package in.projectX.TodoApp.globalExceptionHandler;


import in.projectX.TodoApp.globalExceptionHandler.DTO.ExceptionResponceDTO;
import in.projectX.TodoApp.globalExceptionHandler.DTO.ValidationResponceDTO;
import in.projectX.TodoApp.globalExceptionHandler.customeException.TaskIdNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationResponceDTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String ,String> hashMap = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(er -> {
            String fieldName = er.getField();
            String msg = er.getDefaultMessage();
            hashMap.put(fieldName,msg);
        });

        ValidationResponceDTO responceDTO = new ValidationResponceDTO(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Validation Error!",
                e.getLocalizedMessage(),
                hashMap
        );
        return ResponseEntity.badRequest().body(responceDTO);
    }

    @ExceptionHandler(TaskIdNotFoundException.class)
    public ResponseEntity<ExceptionResponceDTO> handleExceptionResponceDTO(TaskIdNotFoundException e) {
        ExceptionResponceDTO exceptionResponceDTO = new ExceptionResponceDTO(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Id Does Not Exist",
                e.getLocalizedMessage()
        );
        return ResponseEntity.ok().body(exceptionResponceDTO);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponceDTO> handleException(Exception e) {
        ExceptionResponceDTO exceptionResponceDTO = new ExceptionResponceDTO(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "All Rounder Exception",
                e.getLocalizedMessage()
        );
        return ResponseEntity.internalServerError().body(exceptionResponceDTO);
    }


}
