package in.projectX.TodoApp.service;

import in.projectX.TodoApp.DTO.RequestTodoTaskDTO;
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

    public void addTodoTask(RequestTodoTaskDTO requestTodoTaskDTO) {
        TodoTask todoTask = getTodoTask(requestTodoTaskDTO);
        repository.save(todoTask);
    }

    public String setTaskIsCompleted(int id) {
        TodoTask todoTask = repository.findById(id).orElse(null);
        if (todoTask != null) {
            todoTask.setComplete(true);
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

//    View Method!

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

}
