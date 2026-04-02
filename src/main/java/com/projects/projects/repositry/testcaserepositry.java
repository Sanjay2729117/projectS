package com.projects.projects.repositry;

import com.projects.projects.models.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;
public interface testcaserepositry extends JpaRepository<TestCase,UUID> {
    List<TestCase> findByProblemIdAndIsHiddenFalseOrderByOrderIndex(UUID problemId);

    // ✅ All test cases (for submit)
    List<TestCase> findByProblem_IdOrderByOrderIndex(UUID problemId);
}
