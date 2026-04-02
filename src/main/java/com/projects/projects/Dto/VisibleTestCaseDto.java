package com.projects.projects.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VisibleTestCaseDto {

    private String input;
    private String expectedOutput;
}