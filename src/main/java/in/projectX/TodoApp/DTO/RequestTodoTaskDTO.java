package in.projectX.TodoApp.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class RequestTodoTaskDTO {
    @NotBlank
    @NotEmpty
    private String task;
}
