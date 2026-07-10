# Merge Guardian

Merge Guardian is an AI-powered Pull Request Assistant that helps developers analyze Git diffs before creating a Pull Request. Using AI through the Mesh API, it generates meaningful commit messages, PR descriptions, code summaries, risk assessments, and suggested test cases, enabling developers to improve code quality and speed up the review process.

---

## Problem Statement

Developers spend a significant amount of time preparing Pull Requests. Besides writing code, they must create commit messages, write PR descriptions, think about edge cases, identify potential risks, and ensure adequate test coverage. This repetitive process is time-consuming and often inconsistent across teams.

---

## Solution

Merge Guardian leverages AI to analyze a Git diff and automatically generate actionable insights before a Pull Request is submitted. It assists developers by producing a structured review that includes a code summary, commit message, PR description, risk assessment, and recommended test scenarios.

---

## Features (MVP)

- Analyze Git diff using AI
- Generate Conventional Commit messages
- Generate Pull Request descriptions
- Summarize code changes
- Assess implementation risk
- Suggest test cases

---

## Tech Stack

### Frontend
- Angular 18
- Angular Material
- Signals
- Standalone Components

### Backend
- Java 21
- Spring Boot 4.1.0
- Maven

### AI
- Mesh API

---

## MVP Scope

- Paste Git diff
- Analyze with AI
- Display:
  - Code Summary
  - Commit Message
  - PR Description
  - Risk Level
  - Suggested Test Cases

---

## Future Scope

- GitHub Integration
- GitLab Integration
- Bitbucket Integration
- Pull Request Review Comments
- Security Analysis
- Performance Analysis
- Code Smell Detection
- Release Notes Generator
- Team Dashboard
- Analysis History
