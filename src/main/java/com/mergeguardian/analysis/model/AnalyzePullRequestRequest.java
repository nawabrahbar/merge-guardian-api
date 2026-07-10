package com.mergeguardian.analysis.model;

import jakarta.validation.constraints.NotBlank;

public record AnalyzePullRequestRequest(@NotBlank(message = "Git diff must not be blank") String gitDiff) {
}
