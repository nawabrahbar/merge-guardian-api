package com.mergeguardian.common;

public final class ApiPaths {

	public static final String API_VERSION = "/api/v1";

	public static final String PULL_REQUEST = API_VERSION + "/pull-request";

	private ApiPaths() {
		throw new UnsupportedOperationException("This is a utility class and cannot be instantiated.");
	}

}