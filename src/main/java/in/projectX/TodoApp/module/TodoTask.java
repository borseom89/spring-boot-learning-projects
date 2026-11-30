package in.projectX.TodoApp.module;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "todotasklist")
public class TodoTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String task;
    private boolean isComplete;
    private LocalDateTime createAt;
    private LocalDateTime completedAt;
}
