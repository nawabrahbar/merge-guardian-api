package com.mergeguardian.analysis.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mergeguardian.analysis.model.AnalyzePullRequestRequest;
import com.mergeguardian.analysis.model.AnalyzePullRequestResponse;
import com.mergeguardian.analysis.model.RiskLevel;
import com.mergeguardian.analysis.service.PullRequestAnalysisService;

@Service
public class DefaultPullRequestAnalysisServiceImpl implements PullRequestAnalysisService {

	@Override
	public AnalyzePullRequestResponse analyzePullRequest(final AnalyzePullRequestRequest analyzePullRequestRequest) {

		return new AnalyzePullRequestResponse(

				"This is a dummy summary.",

				"feat(dummy): generate dummy commit message",

				"""
						## Summary

						This is a dummy pull request description.

						## Testing

						Dummy testing completed.
						""",

				RiskLevel.LOW,

				List.of("Verify successful execution", "Verify invalid input", "Verify edge cases")

		);

	}

}
