package in.projectX.TodoApp.globalExceptionHandler.customeException;

public class TaskIdNotFoundException extends RuntimeException {
    public TaskIdNotFoundException(String message) {
        super(message);
    }
}
