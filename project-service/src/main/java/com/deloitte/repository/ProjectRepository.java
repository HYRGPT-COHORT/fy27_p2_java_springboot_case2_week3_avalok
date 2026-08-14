package com.deloitte.repository;

import com.deloitte.entity.Project;              // ✅ Fixed
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Integer> {
    List<Project> findByProjectOwner(Integer ownerId);
    Optional<Project> findByProjectName(String projectName);
}