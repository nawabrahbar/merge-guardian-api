package com.mergeguardian.analysis.service;

import com.mergeguardian.analysis.model.AnalyzePullRequestRequest;
import com.mergeguardian.analysis.model.AnalyzePullRequestResponse;

public interface PullRequestAnalysisService {

	AnalyzePullRequestResponse analyzePullRequest(AnalyzePullRequestRequest analyzePullRequestRequest);

}