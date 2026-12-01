package in.projectX.TodoApp.controller;

import in.projectX.TodoApp.DTO.RequestTodoTaskDTO;
import in.projectX.TodoApp.DTO.ResponceTodoTaskDTO;
import in.projectX.TodoApp.module.TodoTask;
import in.projectX.TodoApp.service.TodoTaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class TodoTaskController {
    private final TodoTaskService service;

    @PostMapping("/")
    public ResponseEntity<ResponceTodoTaskDTO> addRequest(@RequestBody @Valid RequestTodoTaskDTO requestTodoTaskDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addTodoTask(requestTodoTaskDTO));
    }


    @PutMapping("/")
    public ResponseEntity<String> SetAsCompleted(@RequestParam int id) {
        return ResponseEntity.ok().body(service.setTaskIsCompleted(id));
    }

    @DeleteMapping("/")
    public ResponseEntity<String> doDelete(@RequestHeader int id) {
        boolean isDeleted = service.isDeleted(id);
        if (isDeleted) {
            return new ResponseEntity<>("Deleted Successfully!",HttpStatus.OK);
        }
        return new ResponseEntity<>("Id Not Found!",HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/")
    public ResponseEntity<List<TodoTask>> viewAllTask() {
        return new ResponseEntity<>(service.viewAllTask(),HttpStatus.OK);
    }


}
