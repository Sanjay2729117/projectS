package com.projects.projects.Dto;

import lombok.Data;
import java.util.UUID;

@Data
public class SubmissionRequestDto {
    private UUID problemId;
    private String code;
    private String language;
}