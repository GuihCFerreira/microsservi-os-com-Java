package com.rocketseat.microservices.tasks;

import org.apache.http.protocol.HTTP;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    private final TasksRepository tasksRepository;

    public TasksController(TasksRepository tasksRepository) {
        this.tasksRepository = tasksRepository;
    }

    @PostMapping
    public ResponseEntity<TasksEntity> createTask(@RequestBody TasksRequest request){
        TasksEntity tasksEntity = new TasksEntity(request);
        TasksEntity createdTask = this.tasksRepository.save(tasksEntity);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

}
