package in.projectX.TodoApp.repository;

import in.projectX.TodoApp.module.TodoTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoTaskRepository extends JpaRepository<TodoTask,Integer> {

}
