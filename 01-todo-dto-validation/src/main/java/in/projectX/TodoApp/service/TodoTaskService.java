package in.projectX.TodoApp.service;

import in.projectX.TodoApp.DTO.RequestTodoTaskDTO;
import in.projectX.TodoApp.DTO.ResponceTodoTaskDTO;
import in.projectX.TodoApp.module.TodoTask;
import in.projectX.TodoApp.repository.TodoTaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoTaskService {
    private final TodoTaskRepository repository;

    public ResponceTodoTaskDTO addTodoTask(RequestTodoTaskDTO requestTodoTaskDTO) {
        TodoTask todoTask = getTodoTask(requestTodoTaskDTO);
        repository.save(todoTask);
        return showTodoTask(todoTask);
    }

    public String setTaskIsCompleted(int id) {
        TodoTask todoTask = repository.findById(id).orElse(null);
        if (todoTask != null) {
            todoTask.setComplete(true);
            todoTask.setCompletedAt(LocalDateTime.now());
            repository.save(todoTask);
            return "Set As Completed!";
        }
        return "Cannot be set as completed!";
    }

    public boolean isDeleted(int id) {
        TodoTask todoTask = repository.findById(id).orElse(null);
        if (todoTask != null) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<TodoTask> viewAllTask() {
        return repository.findAll();
    }
    private TodoTask getTodoTask(RequestTodoTaskDTO requestTodoTaskDTO) {
        TodoTask todoTask = new TodoTask();
        todoTask.setTask(requestTodoTaskDTO.getTask());
        todoTask.setComplete(false);
        todoTask.setCreateAt(LocalDateTime.now());
        return todoTask;
    }

    private ResponceTodoTaskDTO showTodoTask(TodoTask todoTask) {
        ResponceTodoTaskDTO responceTodoTaskDTO = new ResponceTodoTaskDTO();
        responceTodoTaskDTO.setCompleted(todoTask.isComplete());
        responceTodoTaskDTO.setId(todoTask.getId());
        responceTodoTaskDTO.setCreatedAt(todoTask.getCompletedAt());
        responceTodoTaskDTO.setTask(todoTask.getTask());
        return responceTodoTaskDTO;
    }

}
