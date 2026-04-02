package com.projects.projects.repositry;

import com.projects.projects.Dto.ProblemCardDto;
import com.projects.projects.models.Problem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface problemrepositry extends JpaRepository<Problem, UUID> {
    List<ProblemCardDto> findAllProjectedBy(Pageable pageable);
}
