package com.projects.projects.Controller;

import com.projects.projects.Dto.SubmissionRequestDto;
import com.projects.projects.service.ProblemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/submissions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SubmissionController {

    private final ProblemService problemService;

    // 🔥 RUN
    @PostMapping("/run")
    public ResponseEntity<?> run(@RequestBody SubmissionRequestDto request) {
        return ResponseEntity.ok(problemService.runCode(request));
    }

    // 🔥 SUBMIT
    @PostMapping("/submit")
    public ResponseEntity<?> submit(@RequestBody SubmissionRequestDto request) {
        return ResponseEntity.ok(problemService.submitCode(request));
    }
}