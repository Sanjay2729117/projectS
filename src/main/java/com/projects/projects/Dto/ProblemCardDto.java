package com.projects.projects.Dto;

import com.projects.projects.enums.Difficulty;

import java.util.UUID;

public interface ProblemCardDto {
    UUID getId();
    String getTitle();
    Difficulty getDifficulty();
}
