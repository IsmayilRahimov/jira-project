package org.example.jiraproject.model.mongo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data // lombokun anotasiyasi
@Document("task-jira") // taskjira adinda collection yaradiriq
@NoArgsConstructor //  bos constructor yaradiriq
@AllArgsConstructor  // butun fildsleri istifade etmek ucun yaraditdigimiz constructor
public class Task { // bu task entity ayrica tasklari idare etmek  ucun yaradilir

    @Id
    private String id;  // mongo dbde default id String formasinda olur

    private String title;   // task basligi
    private String description; // task haqqinda melumat , tesviri
    private String status;     // taskin statusu
    private LocalDate dueDate; // son tarix

}
