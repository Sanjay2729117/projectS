package com.projects.projects.service;

import com.projects.projects.Dto.ProblemCardDto;
import com.projects.projects.Dto.ProblemDetailDto;
import com.projects.projects.Dto.SubmissionRequestDto;
import com.projects.projects.Dto.VisibleTestCaseDto;
import com.projects.projects.models.TestCase;
import com.projects.projects.repositry.testcaserepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.projects.projects.repositry.problemrepositry;
import com.projects.projects.models.Problem;
import java.util.stream.Collectors;
import java.util.*;

@Service
public class ProblemService {
    @Autowired
    problemrepositry problemrepositry;
    @Autowired
    testcaserepositry testCaseRepository;

    private final CodeExecutionService codeExecutionService;
    ProblemService(CodeExecutionService codeExecutionService){
        this.codeExecutionService = codeExecutionService;
    }

    // 🔥 RUN (visible test cases)
    public Map<String, Object> runCode(SubmissionRequestDto request) {

        List<TestCase> visibleCases =
                testCaseRepository.findByProblemIdAndIsHiddenFalseOrderByOrderIndex(
                        request.getProblemId()
                );

        List<Map<String, Object>> results = new ArrayList<>();
        int passedCount = 0;

        for (TestCase tc : visibleCases) {

            Map<String, Object> execResult = codeExecutionService.execute(
                    request.getCode(),
                    request.getLanguage(),
                    tc.getInput()
            );

            String output = ((String) execResult.get("output")).trim();
            String expected = tc.getExpectedOutput().trim();

            boolean passed = output.equals(expected);
            if (passed) passedCount++;

            Map<String, Object> result = new HashMap<>();
            result.put("input", tc.getInput());
            result.put("output", output);
            result.put("expectedOutput", expected);
            result.put("passed", passed);
            result.put("status", passed ? "Passed" : "Failed");

            results.add(result);
        }

        return Map.of(
                "type", "RUN",
                "passed", passedCount,
                "total", results.size(),
                "results", results
        );
    }

    // 🔥 SUBMIT (all test cases)
    public Map<String, Object> submitCode(SubmissionRequestDto request) {

        List<TestCase> allCases =
                testCaseRepository.findByProblem_IdOrderByOrderIndex(
                        request.getProblemId()
                );

        List<Map<String, Object>> results = new ArrayList<>();
        int passedCount = 0;
        int index = 1;

        for (TestCase tc : allCases) {

            Map<String, Object> execResult = codeExecutionService.execute(
                    request.getCode(),
                    request.getLanguage(),
                    tc.getInput()
            );

            String output = ((String) execResult.get("output")).trim();
            String expected = tc.getExpectedOutput().trim();

            boolean passed = output.equals(expected);
            if (passed) passedCount++;

            Map<String, Object> result = new HashMap<>();
            result.put("testCase", index);
            result.put("status", passed ? "Passed" : "Failed");

            // 🔥 Show details ONLY if failed
            if (!passed) {
                result.put("input", tc.getInput());
                result.put("expectedOutput", expected);
                result.put("userOutput", output);
            }

            results.add(result);
            index++;
        }

        String finalStatus = (passedCount == allCases.size())
                ? "Accepted"
                : "Wrong Answer";

        return Map.of(
                "type", "SUBMIT",
                "status", finalStatus,
                "passed", passedCount,
                "total", allCases.size(),
                "results", results
        );
    }
    public List<ProblemCardDto> getProblem(int start, int end) {
        return problemrepositry.findAllProjectedBy(PageRequest.of(start,end));
    }
    public ProblemDetailDto getProblemWithVisibleTestCases(UUID problemId) {

        Problem problem = problemrepositry.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found"));


        List<TestCase> visibleCases =
                testCaseRepository.findByProblemIdAndIsHiddenFalseOrderByOrderIndex(problemId);

        List<VisibleTestCaseDto> testCaseDtos = visibleCases.stream()
                .map(tc -> VisibleTestCaseDto.builder()
                        .input(tc.getInput())
                        .expectedOutput(tc.getExpectedOutput())
                        .build())
                .collect(Collectors.toList());

        return ProblemDetailDto.builder()
                .id(problem.getId())
                .title(problem.getTitle())
                .description(problem.getDescription())
                .difficulty(problem.getDifficulty() != null
                        ? problem.getDifficulty().name()
                        : null)
                .inputFormat(problem.getInputFormat())
                .outputFormat(problem.getOutputFormat())
                .sampleInput(problem.getSampleInput())
                .sampleOutput(problem.getSampleOutput())
                .testCases(testCaseDtos)
                .build();
    }
    public Problem addProblem(Problem problem) {

        if (problem.getTestCases() != null) {
            problem.getTestCases().forEach(tc -> {
                tc.setProblem(problem);   // 💥 THIS FIXES EVERYTHING
            });
        }
        return problemrepositry.save(problem);
    }
}
