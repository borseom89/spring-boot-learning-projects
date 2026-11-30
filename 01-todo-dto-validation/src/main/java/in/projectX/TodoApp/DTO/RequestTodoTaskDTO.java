package in.projectX.TodoApp.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RequestTodoTaskDTO {
    @NotBlank
    @NotEmpty
    @NotNull
    private String task;
}
