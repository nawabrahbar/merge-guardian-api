package com.mergeguardian.analysis.model;

import java.util.List;

public record AnalyzePullRequestResponse(

		String summary,

		String commitMessage,

		String pullRequestDescription,

		RiskLevel risk,

		List<String> suggestedTests

) {
}