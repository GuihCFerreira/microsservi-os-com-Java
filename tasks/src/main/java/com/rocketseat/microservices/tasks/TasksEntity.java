package com.rocketseat.microservices.tasks;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity(name = "Task")
@Table(name = "task")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TasksEntity {

    public TasksEntity(TasksRequest tasksRequest) {
        this.title = tasksRequest.title();
        this.email = tasksRequest.email();
        this.dueDate = tasksRequest.dueDate();
        this.notified = tasksRequest.notified();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String email;

    private LocalDateTime dueDate;

    private boolean notified;

    @Override
    public String toString() {
        return "TasksEntity{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", email='" + email + '\'' +
                ", dueDate=" + dueDate +
                ", notified=" + notified +
                '}';
    }
}
