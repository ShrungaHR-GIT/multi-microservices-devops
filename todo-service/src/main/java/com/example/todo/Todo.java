package com.example.todo;
import jakarta.persistence.*;
@Entity
public class Todo {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String title;
  private boolean done;
  public Todo(){} public Todo(String title){this.title=title;this.done=false;}
  public Long getId(){return id;} public String getTitle(){return title;} public boolean isDone(){return done;}
  public void setId(Long id){this.id=id;} public void setTitle(String title){this.title=title;} public void setDone(boolean done){this.done=done;}
}