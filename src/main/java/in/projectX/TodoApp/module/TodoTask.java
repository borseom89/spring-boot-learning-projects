package in.projectX.TodoApp.module;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "todotasklist")
public class TodoTask {
    private int id;
    private String task;
    private boolean isComplete;
    private LocalDateTime createAt;
    private LocalDateTime completedAt;
}
