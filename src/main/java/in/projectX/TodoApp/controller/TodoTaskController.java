package in.projectX.TodoApp.controller;

import in.projectX.TodoApp.DTO.RequestTodoTaskDTO;
import in.projectX.TodoApp.DTO.ResponceTodoTaskDTO;
import in.projectX.TodoApp.service.TodoTaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
@RequiredArgsConstructor
public class TodoTaskController {
    private final TodoTaskService service;

    @PostMapping("/")
    public ResponseEntity<ResponceTodoTaskDTO> addRequest(@RequestBody RequestTodoTaskDTO requestTodoTaskDTO) {
        return new ResponseEntity<>(service.addTodoTask(requestTodoTaskDTO), HttpStatus.CREATED);
    }





}
