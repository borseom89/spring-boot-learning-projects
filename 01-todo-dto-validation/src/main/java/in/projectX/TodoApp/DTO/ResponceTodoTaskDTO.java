package in.projectX.TodoApp.DTO;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResponceTodoTaskDTO {
    private int id;
    private String task;
    private LocalDateTime createdAt;
    private boolean isCompleted;
}
