package com.projects.projects.Controller;

import com.projects.projects.Dto.ProblemCardDto;
import com.projects.projects.Dto.ProblemDetailDto;
import com.projects.projects.models.Problem;
import com.projects.projects.service.ProblemService;
import jakarta.validation.Valid;
import org.hibernate.mapping.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/problems")
public class ProblemController {
    private final ProblemService problemService;
    @GetMapping("/{id}")
    public ResponseEntity<ProblemDetailDto> getProblemWithTestCases(@PathVariable UUID id) {
        return ResponseEntity.ok(
                problemService.getProblemWithVisibleTestCases(id)
        );
    }
    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }
    @GetMapping
    public List<ProblemCardDto> getProblem(@RequestParam(defaultValue = "0") int start,
                                           @RequestParam(defaultValue = "10") int end ){
        return problemService.getProblem(start, end);
    }
    @PostMapping
    public Problem addProblem(@RequestBody Problem problem){
        return problemService.addProblem(problem);
    }

}