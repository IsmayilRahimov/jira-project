package org.example.jiraproject.controller;

import lombok.RequiredArgsConstructor;
import org.example.jiraproject.model.mongo.Task;
import org.example.jiraproject.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/getAll")
    public List<Task> getAll() {       // butun tasklari  getir :
        // List Task birden cox tasklari cagiranda istifade olunur:
        return taskService.getAll();  // service layerden tasklari datani alir ve qaytarir:
    }

    @PostMapping("/create") // yeni task yaratmaq ve save etmek
    public Task create(@RequestBody Task task) {
        return taskService.createtask(task);
    }

    @PutMapping("/update/{id}")
    public Task update(@PathVariable String id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @GetMapping("getById/{id}") // id-e gore task tapmaq
    public Task getTaskById(@PathVariable String id) {
        return taskService.findById(id);
    }

    @DeleteMapping("/deleteById/{id}")
    public String deleteTask(@PathVariable String id) {
        return taskService.deleteTask(id);

    }


}
