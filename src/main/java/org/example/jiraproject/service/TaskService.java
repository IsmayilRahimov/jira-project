package org.example.jiraproject.service;

import lombok.RequiredArgsConstructor;
import org.example.jiraproject.model.Task;
import org.example.jiraproject.repository.TaskRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    // butun tasklari oxumaq
    public List<Task> getAll() {  // butun tasklari oxumaq ucun
        return taskRepository.findAll();  // qaytarir
    }

    // yeni task yaratmaq
    public Task createtask(Task task) {
        return taskRepository.save(task);
    }

    // men burada deyiremki mene bir ID ver.Birde yeni melumatlari ver, men onu tapim ve update edim yenileyim:
    // String ID DB-e gondereceyim Id-nin requestidir.
    public Task updateTask(String id, @NotNull Task taskDetails) {
        Task existing = taskRepository.findById(id) // DB-da hemin ID- e gore task axtarir eger tapirsa Existing adli deyisene yazir:
                .orElseThrow(() -> new RuntimeException("Task not found with id - " + id)); // eger tapmasa bele bir xeta verir :
        existing.setTitle(taskDetails.getTitle());
        existing.setStatus(taskDetails.getStatus());
        existing.setDescription(taskDetails.getDescription());
        existing.setDueDate(taskDetails.getDueDate());
        return taskRepository.save(existing);

    }


    //  id-e gore task tapmaq axtarmaq
    public Task findById(String id) {
        return taskRepository.findById(id).orElse(null);
    }

    // Id -e gore tasklari silmek
    public String deleteTask(String id) {
        Optional<Task> existing = taskRepository.findById(id); // gedib bu ID-de olan taski axtarir

        if (existing.isPresent()) {  // eger tapibsa  yeni truedursa
            taskRepository.deleteById(id);  // tapdigin ID-ni sil
            return "Task :" + id + " deleted successfully.";
        }else { // yox eger tapilmadisa eksi oldusa bele cavab qaytar
            return "Task :" + id + " not found.";
        }
    }
}


