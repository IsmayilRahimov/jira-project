package org.example.jiraproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "org.example.jiraproject.repository")
@EnableMongoRepositories(basePackages = "org.example.jiraproject.mongorepository")
public class JiraProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(JiraProjectApplication.class, args);
    }

}
