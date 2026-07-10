package com.mergeguardian.analysis.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mergeguardian.analysis.model.AnalyzePullRequestRequest;
import com.mergeguardian.analysis.model.AnalyzePullRequestResponse;
import com.mergeguardian.analysis.service.PullRequestAnalysisService;
import com.mergeguardian.common.ApiPaths;
import com.mergeguardian.common.EndpointPaths;

import jakarta.validation.Valid;

@RestController
@RequestMapping(ApiPaths.PULL_REQUEST)
public class PullRequestAnalysisController {

	private final PullRequestAnalysisService pullRequestAnalysisService;

	public PullRequestAnalysisController(final PullRequestAnalysisService pullRequestAnalysisService) {
		this.pullRequestAnalysisService = pullRequestAnalysisService;
	}

	@PostMapping(EndpointPaths.ANALYZE)
	public ResponseEntity<AnalyzePullRequestResponse> analyzePullRequest(
			@Valid @RequestBody final AnalyzePullRequestRequest analyzePullRequestRequest) {

		final AnalyzePullRequestResponse analyzePullRequestResponse = pullRequestAnalysisService
				.analyzePullRequest(analyzePullRequestRequest);

		return ResponseEntity.ok(analyzePullRequestResponse);
	}

}