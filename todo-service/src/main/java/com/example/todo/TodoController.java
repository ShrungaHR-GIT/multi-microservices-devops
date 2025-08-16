package com.example.todo;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")
public class TodoController {
  private final TodoRepository repo;
  public TodoController(TodoRepository repo){ this.repo = repo; }
  @GetMapping public List<Todo> all(){ return repo.findAll(); }
  @PostMapping public Todo create(@RequestBody Todo t){ return repo.save(t); }
  @PutMapping("/{id}") public Todo update(@PathVariable Long id, @RequestBody Todo t){
    return repo.findById(id).map(ex-> { ex.setTitle(t.getTitle()); ex.setDone(t.isDone()); return repo.save(ex);}).orElse(null);
  }
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ repo.deleteById(id); }
}