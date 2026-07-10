# Merge Guardian Architecture

## Overview

Merge Guardian is an AI-powered Pull Request Assistant that analyzes Git diffs and generates actionable insights before a Pull Request is created.

The backend exposes REST APIs that accept a Git diff, forwards it to the Mesh AI API with a carefully crafted prompt, processes the AI response, and returns structured data to the frontend.

---

## High Level Architecture

```text
                Angular UI
                     │
                     │ REST
                     ▼
        Spring Boot Backend
                     │
                     │
         Prompt Builder Service
                     │
                     ▼
             Mesh AI API
                     │
                     ▼
            AI JSON Response
                     │
                     ▼
           Analysis Response
```

---

## Request Flow

1. User pastes a Git diff.
2. Frontend sends the diff to the backend.
3. Backend validates the request.
4. Backend constructs an AI prompt.
5. Backend sends the prompt to the Mesh API.
6. AI analyzes the Git diff.
7. AI returns structured JSON.
8. Backend validates and maps the response.
9. Frontend displays the analysis.

---

## Backend Modules

```
com.mergeguardian

├── analysis
│   ├── controller
│   ├── service
│   └── dto
│
├── ai
│   ├── client
│   ├── prompt
│   ├── parser
│   └── dto
│
├── config
├── common
├── exception
└── validation
```

---

## REST API

### POST /api/v1/analysis

Request

```json
{
  "gitDiff": "..."
}
```

Response

```json
{
  "summary": "...",
  "commitMessage": "...",
  "prDescription": "...",
  "risk": "LOW",
  "suggestedTests": [
    "...",
    "..."
  ]
}
```

---

## AI Responsibilities

The AI is responsible for:

- Summarizing code changes
- Generating Conventional Commit messages
- Writing Pull Request descriptions
- Assessing implementation risk
- Suggesting test cases

---

## Future Enhancements

- GitHub Integration
- GitLab Integration
- Bitbucket Integration
- Security Review
- Performance Review
- Code Smell Detection
- Release Notes
- Analysis History
- Team Collaboration
