package in.projectX.TodoApp.globalExceptionHandler.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
public class ValidationResponceDTO {
    private LocalDateTime dateTime;
    private int statusCode;
    private String message;
    private String error;
    private Map<String,String> map;
}
