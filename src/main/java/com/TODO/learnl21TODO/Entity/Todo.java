package com.TODO.learnl21TODO.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "todos")
@Getter
@Setter
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false ,length = 150)
    private String title;
    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "is_completed" ,nullable = false)
    private boolean isCompleted;
    @Column(name = "deleted" , nullable = false)
    private boolean deleted;
    @Column(name = "trashed" , nullable = false)
    private boolean trashed;
    @Column(name = "deadline")
    private LocalDateTime deadline;

    @Column(name = "created_at" ,nullable = false,updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant created_At;
    @Column(name = "update_at" ,nullable = false)
    @Setter(AccessLevel.NONE)
    private Instant updated_At;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Priority priority = Priority.MEDIUM;
    @PrePersist
    protected void onCreate(){
        Instant now = Instant.now();
        this.created_At =now;
        this.updated_At=now;
    }
    @PreUpdate
    protected  void onUpdate(){
        this.updated_At = Instant.now();

    }

}
