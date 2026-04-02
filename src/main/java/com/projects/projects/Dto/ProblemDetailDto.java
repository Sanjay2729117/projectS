package com.projects.projects.Dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
@Builder
public class ProblemDetailDto {

    private UUID id;
    private String title;
    private String description;
    private String difficulty;

    private String inputFormat;
    private String outputFormat;

    private String sampleInput;
    private String sampleOutput;

    private List<VisibleTestCaseDto> testCases;
}