# ExpenseFlow Automation Framework

A UI test automation framework for the ExpenseFlow MERN application, built using **Java, Selenium WebDriver, TestNG, and Maven**.

## Overview

This project automates important user workflows in ExpenseFlow to validate application functionality and identify UI-level regressions.

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- IntelliJ IDEA
- Chrome

## Framework Architecture

The project follows the Page Object Model (POM) design pattern.

```text
src/
├── main/java/
│   ├── base/
│   │   └── BasePage.java
│   ├── pages/
│   │   ├── LoginPage.java
│   │   ├── SignupPage.java
│   │   └── DashboardPage.java
│   └── utils/
└── test/java/
    ├── base/
    │   └── BaseTest.java
    └── tests/
        ├── LoginTest.java
        └── SignupTest.java
```

### Architecture responsibilities

- **BaseTest:** Browser setup and teardown.
- **BasePage:** Reusable Selenium operations and explicit waits.
- **Page Objects:** Page locators and user interactions.
- **Test Classes:** Test scenarios and assertions.

## Automated Test Scenarios

### Login
- Verify login with valid credentials.
- Verify login with invalid credentials.
- Verify login with multiple datasets using TestNG DataProvider.
- Verify logout functionality.

### Signup
- Verify successful signup.
- Verify duplicate email handling.
- Verify invalid email validation.

## Key Features

- Page Object Model architecture.
- Reusable browser setup and teardown.
- Explicit waits.
- TestNG annotations and assertions.
- Data-driven testing using DataProvider.
- JavaScript alert handling.
- Maven test execution and Surefire reports.

## Run the Tests

Clone the repository:

```bash
git clone YOUR_REPOSITORY_URL
```

Navigate into the project:

```bash
cd ExpenseFlow-Automation
```

Run the test suite:

```bash
mvn clean test
```

## Test Reports

Maven Surefire generates execution reports under:

```text
target/surefire-reports/
```

The reports contain test execution summaries, failures, errors, skipped tests, and execution details.

## Application Under Test

ExpenseFlow is a MERN-based expense tracking application.

Frontend: https://expenseflow-frontend-kyjq.onrender.com/

## Future Improvements

- Automatic screenshots on test failure.
- Additional dashboard and expense-management test cases.
- Cross-browser execution.
- CI integration using GitHub Actions.

---

**Note:** Test credentials should be supplied privately and must not be committed to the repository.

My recommendation:- Use environment variables for this project. It's simple, secure when configured correctly,
and teaches you a practice used in professional automation frameworks.
