# Taskio — Katalon Automation Testing

A web UI test automation project for **Taskio (Plainthing Studio)**, an agency task and project management application. This repository contains the Katalon Studio project used to automate selected test cases as part of a broader software testing process.

> **Project role:** Fullstack & QA  
> **Project period:** 2026 · 2 months  
> **Testing focus:** Web UI · Manual Testing · Automation Testing

---

## Table of Contents

- [Project Overview](#project-overview)
- [Application Under Test](#application-under-test)
- [Project Objectives](#project-objectives)
- [Testing Approach](#testing-approach)
- [Testing Scope](#testing-scope)
- [Test Environment](#test-environment)
- [Repository Structure](#repository-structure)
- [Getting Started](#getting-started)
- [Test Execution Workflow](#test-execution-workflow)
- [Test Documentation](#test-documentation)
- [Bug Reporting and Test Summary](#bug-reporting-and-test-summary)
- [Retesting and Regression Testing](#retesting-and-regression-testing)
- [Learning Outcomes](#learning-outcomes)

---

## Project Overview

Taskio is a QA and test automation project for a web-based agency management application. The application is designed to help creative agencies manage projects, tasks, clients, employees, and performance through a centralized platform.

The testing work follows the **Software Testing Life Cycle (STLC)**, starting from requirement analysis and test planning, then test design and execution, followed by defect reporting, retesting, regression testing, and test closure.

This repository focuses on the **Katalon Studio Web UI automation artifacts**. It is not the source-code repository for the Taskio web application itself.

## Application Under Test

**Application:** Taskio (referred to as Plainthing Studio in the project presentation)  
**Platform:** Web application  
**Application URL used during testing:** `http://127.0.0.1:8000`  
**Environment:** Local

The application supports agency operations, including project and task coordination, client management, employee management, and reporting.

## Project Objectives

- Validate application functionality against documented requirements.
- Design structured test scenarios and detailed test cases.
- Verify valid, invalid, and boundary input conditions.
- Perform manual testing and automate selected web UI test cases.
- Record and analyze failed test cases.
- Document defects so they can be reproduced and fixed.
- Retest fixes and perform regression testing.
- Prepare test documentation and a test summary.

## Testing Approach

The testing process combines manual testing with selected automation using Katalon Studio.

### Testing Methods

| Method | Purpose |
|---|---|
| **Black Box Testing** | Validate application behavior through inputs and outputs without relying on internal implementation details. |
| **Negative Testing** | Check how the application handles invalid inputs and unexpected conditions, including whether appropriate validation messages are displayed. |
| **Boundary Value Analysis (BVA)** | Verify input values at and around defined minimum and maximum limits, such as a project deadline. |

### Software Testing Life Cycle

1. **Requirement Analysis & Test Planning** — identify features in scope, define the testing approach, prepare test data, and establish PASS/FAIL, severity, and priority criteria.
2. **Test Scenario Design** — translate requirements into scenarios and organize them by application module.
3. **Test Case Design** — expand scenarios into test cases with preconditions, test steps, test data, and expected results.
4. **Test Environment & Data Preparation** — prepare the application, browser, tools, user accounts, and valid/invalid test data.
5. **Test Execution** — execute test cases manually and automate selected cases with Katalon Studio.
6. **Bug Analysis & Reporting** — investigate failed cases, distinguish application defects from test execution mistakes, and document confirmed defects.
7. **Retesting & Regression Testing** — verify fixes and check that changes have not affected existing functionality.
8. **Test Closure** — document the testing outcome against the exit criteria defined in the test plan.

## Testing Scope

The project presentation identifies the following application modules as part of the testing scope:

| Module | Testing focus |
|---|---|
| Authentication & Authorization | Login and access control |
| Master Data | Master data functionality |
| Project Management | Project-related operations and validation |
| Client Management | Client management functionality |
| Project Payment | Project payment functionality |
| Task Management | Task-related operations |
| Employee Management | Employee management functionality |
| Profile & Account Settings | User profile and account settings |
| Report | Reporting functionality |
| AI Assistant | AI assistant functionality |

### Example Test Scenario Breakdown

The project presentation illustrates how a high-level scenario such as **“User can create a new project”** can be divided into more specific test cases:

- Verify that a project cannot be created when required data is missing.
- Verify that a user can create a new project.
- Verify that a project deadline cannot be set in the past.

These examples describe the test design documented in the presentation; they should not be interpreted as a complete inventory of the automated test cases in this repository.

## Test Environment

The following environment is documented in the project presentation and repository configuration.

| Component | Configuration |
|---|---|
| Application | Taskio / Plainthing Studio |
| Platform | Web application |
| Environment | Local |
| Application URL | `http://127.0.0.1:8000` |
| Browser | Google Chrome |
| Automation tool | Katalon Studio |
| Bug tracking | Jira and Google Sheets |
| Build configuration | Gradle |
| Katalon project type | `WEBUI` |
| Katalon project configuration version | `11.5.0` |
| Katalon Gradle plugin | `0.2.0` |

**Note:** The Katalon version above is the version recorded in `TM_Test.prj`. It is project metadata, not a separately verified minimum-version requirement.

## Repository Structure

```text
TaskioKatalon/
├── .github/
│   └── ISSUE_TEMPLATE/
├── .settings/
├── Data Files/
├── Include/
│   └── config/
├── Object Repository/
├── Profiles/
├── Scripts/
├── Test Cases/
├── Test Suites/
├── settings/
├── .gitignore
├── TM_Test.prj
├── build.gradle
└── console.properties
```

| Directory / File | Description |
|---|---|
| `Test Cases/` | Katalon test case artifacts. |
| `Test Suites/` | Test suite definitions for organizing test execution. |
| `Object Repository/` | Repository of web elements used by UI automation. |
| `Data Files/` | Test data resources used by the project. |
| `Profiles/` | Execution profiles and related configuration. |
| `Scripts/` | Supporting scripts. |
| `Include/config/` | Project configuration resources. |
| `TM_Test.prj` | Main Katalon Studio project file. |
| `build.gradle` | Gradle build configuration and Katalon Gradle plugin declaration. |
| `console.properties` | Katalon console configuration. |

## Getting Started

### Prerequisites

- Katalon Studio installed and activated.
- Access to the Taskio / Plainthing Studio web application in a test environment.
- Google Chrome installed.
- Access to this repository.

### 1. Clone the Repository

```bash
git clone https://github.com/jayyidjidan/TaskioKatalon.git
```

### 2. Open the Katalon Project

1. Launch Katalon Studio.
2. Open the cloned `TaskioKatalon` folder as an existing project.
3. Open `TM_Test.prj` if the project is not opened automatically.
4. Allow Katalon Studio to load the project resources.

### 3. Check the Test Environment

Before execution:

1. Make sure the Taskio web application is running in the intended test environment.
2. Confirm that the application URL is reachable. The URL documented for this project is `http://127.0.0.1:8000`.
3. Make sure Google Chrome is available.
4. Check that the required test data and user accounts are prepared.
5. Confirm that the execution profile and test configuration match the target environment.

### 4. Execute Tests

1. Open **Test Cases** in the Tests Explorer to run an individual test case.
2. Open **Test Suites** to execute a grouped set of test cases.
3. Select the intended browser and execution profile.
4. Start the execution and review the results in Katalon Studio.

> The exact test case and test suite names depend on the artifacts currently stored in the repository.

## Test Execution Workflow

### Manual Testing

Manual execution follows the test case documentation:

1. **Preconditions** — prepare the application state and data required by the test case.
2. **Execute** — perform each documented test step.
3. **Oracle / Result Verification** — compare the actual result with the expected result.
4. **PASS** — mark the test as passed when the actual result matches the expected result.
5. **FAIL** — mark the test as failed when the actual result differs from the expected result.

### Automation Testing with Katalon Studio

Selected test cases are automated using Katalon Studio. The workflow described in the project presentation includes:

1. Select test cases suitable for automation.
2. Use **Spy Web** to capture web elements.
3. Create test case steps based on the documented test procedures.
4. Execute the automated test cases.
5. Review the execution results.
6. Prepare a test summary report.

<img width="1280" height="720" alt="image" src="https://github.com/user-attachments/assets/f639ff22-09c2-48ba-8cc0-4c9cd20d440d" />
<img width="1280" height="720" alt="image" src="https://github.com/user-attachments/assets/1739e271-1960-4af9-9911-f5ccea436410" />



## Test Documentation

The supporting test artifacts are available through the following project resources:

<img width="1920" height="869" alt="image" src="https://github.com/user-attachments/assets/05eb1a25-6243-49a4-af53-36983ea885ec" />


| Artifact | Description | Resource |
|---|---|---|
| Test Plan | Requirements, testing scope, approach, criteria, and test preparation. | [Open Test Plan](https://drive.google.com/file/d/1aGntfhlX7r2KDZQAG0rH92mcl29HpMiN/view?usp=sharing) |
| Test Scenario | Requirement-based scenarios organized by application module. | [Open Test Scenario](https://docs.google.com/spreadsheets/d/1RQwTY7siUgBgXGQi-QaUDd2T0RHMEkqx/edit?usp=sharing) |
| Test Case | Detailed test cases derived from the scenarios. | [Open Test Case](https://docs.google.com/spreadsheets/d/1RQwTY7siUgBgXGQi-QaUDd2T0RHMEkqx/edit?gid=132562752#gid=132562752) |
| Test Data | Prepared data for test execution. | [Open Test Data](https://docs.google.com/spreadsheets/d/1h8xT2oYGe8YwxZhTpGLqSv9OqgDZVce8/edit?usp=sharing) |
| Automation Project | Katalon Studio Web UI automation repository. | [Open GitHub Repository](https://github.com/jayyidjidan/TaskioKatalon) |

## Bug Reporting and Test Summary

Failed test cases are analyzed to determine whether the cause is an application defect or an issue during test execution, such as incorrect test data.

Confirmed defects are documented in Jira or Google Sheets to support communication and collaboration with developers.

### Bug Report Fields

The project uses the following fields for defect documentation:

- Bug Title
- Severity
- Priority
- Assignee
- Reporter
- Test Case Reference
- Environment
- Preconditions
- Test Data
- Expected Result
- Actual Result
- Impact

Severity describes the impact of a defect on the application, while priority indicates how urgently it should be addressed.

### Bug Management & Test Summary Resources

| Artifact | Resource |
|---|---|
| Bug Report Management (Jira) | [Open Jira Project](https://kumalalaless-1788956170325.atlassian.net/jira/software/projects/KAN/list?jql=project+%3D+KAN+ORDER+BY+cf%5B10019%5D+ASC&atlOrigin=eyJpIjoiYjE2NjliZDM1MzQ3NGZkMTkzNjU2NjhjZDI0ZGIxZGYiLCJwIjoiaiJ9) |
| Test Summary Report | [Open Test Summary](https://docs.google.com/presentation/d/1yMyn111Ptu3ZYMuqGi8w9MwYIf_WpOgf/edit?usp=sharing) |
| Bug Report Management (Sheet) | [Open Bug Report Sheet](https://docs.google.com/spreadsheets/d/1M-UbpbI6ozSPbU3OLZ9dGRS1lABAun0x/edit?usp=sharing) |

## Retesting and Regression Testing

After defects are fixed:

- **Retesting** — execute the relevant failed test cases again to verify that the reported defects have been resolved.
- **Regression Testing** — execute relevant existing test cases to check that the fixes or changes have not negatively affected other functionality.
- **Test Closure** — document the final testing status when the exit criteria in the test plan have been met.

## Learning Outcomes

Through this project, I gained practical experience in:

- **STLC:** Understanding the testing lifecycle, from planning and execution to defect reporting and regression testing.
- **Test Design:** Translating requirements into test scenarios, structured test cases, and test data.
- **Test Analysis:** Reviewing failed test cases, identifying defects, and investigating possible root causes.
- **Test Automation:** Learning the fundamentals of web UI automation with Katalon Studio.
- **Defect Management:** Documenting defects with clear reproduction details and impact information.
- **QA Documentation:** Preparing test plans, test reports, and supporting testing artifacts.

### Next Learning Steps

The next areas identified for further learning are API Testing, broader test automation coverage, and Database Testing.

---

**Project:** Taskio — Agency Task Management Testing  
**Role:** Fullstack & QA  
**Year:** 2026
