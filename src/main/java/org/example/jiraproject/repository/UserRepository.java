package org.example.jiraproject.repository;

import org.example.jiraproject.model.UsersOr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<UsersOr, Long> {
    Optional<UsersOr> findByUsername(String username); // login ucun istifade oluna biler:
}
