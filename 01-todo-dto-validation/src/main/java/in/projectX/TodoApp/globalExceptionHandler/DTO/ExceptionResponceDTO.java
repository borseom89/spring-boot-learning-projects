package in.projectX.TodoApp.globalExceptionHandler.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ExceptionResponceDTO {
    private LocalDateTime time;
    private int statusCode;
    private String message;
    private String error;
}
