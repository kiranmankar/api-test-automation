# API Test Automation Framework

A Java-based API automation framework built using **REST Assured, TestNG, Maven, and Allure**. Designed to provide reusable API testing, structured test execution, validation, and continuous integration through GitHub Actions.

## Project Overview

This framework automates REST API testing against [JSONPlaceholder](https://jsonplaceholder.typicode.com/), covering CRUD operations, negative scenarios, boundary conditions, and JSON Schema validation.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| REST Assured | API automation |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Allure | Test reporting |
| Log4j2 | Logging |
| Git & GitHub | Version control |
| GitHub Actions | CI automation |

## Framework Features

- Reusable API client and request/response specifications
- Centralised configuration and endpoint management
- GET, POST, PUT, PATCH, and DELETE testing
- Positive and negative API scenarios
- Boundary and validation testing
- JSON Schema validation
- Data-driven testing using JSON test data
- Structured logging
- Allure test reporting
- Automated CI execution using GitHub Actions

## Project Structure

```text
api-test-automation/
├── .github/
│   └── workflows/
│       └── api-automation-ci.yml
├── src/
│   └── test/
│       ├── java/com/atlas/
│       │   ├── authentication/
│       │   ├── clients/
│       │   ├── config/
│       │   ├── constants/
│       │   ├── listeners/
│       │   ├── models/
│       │   ├── schema/
│       │   ├── specifications/
│       │   ├── tests/
│       │   └── utils/
│       └── resources/
│           ├── config/
│           ├── schemas/
│           ├── suites/
│           └── testdata/
├── pom.xml
└── README.md
```

## Test Coverage

| Test Category | Coverage |
|---|---|
| GET | Retrieve users |
| POST | Create users |
| PUT | Update users |
| PATCH | Partially update users |
| DELETE | Delete users |
| Negative Testing | Invalid API scenarios |
| Boundary Testing | Boundary conditions |
| Schema Testing | JSON Schema validation |

## Prerequisites

- Java JDK 17
- Apache Maven
- Git
- Eclipse IDE or another Java IDE

Verify Java and Maven:

```bash
java -version
mvn -version
```

## Running the Tests

Clone the repository:

```bash
git clone https://github.com/kiranmankar/api-test-automation.git
```

Navigate into the project:

```bash
cd api-test-automation
```

Execute the complete test suite:

```bash
mvn clean test
```

## Allure Reporting

Generate the Allure report:

```bash
mvn allure:report -Dallure.results.directory=allure-results
```

Open the generated report:

```bash
start target/site/allure-maven-plugin/index.html
```

## Continuous Integration

This project uses GitHub Actions to automate test execution.

The pipeline:
1. Checks out the repository.
2. Sets up Java 17.
3. Restores Maven dependency cache.
4. Executes `mvn clean test`.
5. Uploads Allure results as a workflow artifact.

The workflow runs on pushes and pull requests targeting the `main` branch. Manual execution is also supported.

## API Under Test

**JSONPlaceholder** — a free fake REST API for testing and prototyping.

Base URL:

```text
https://jsonplaceholder.typicode.com
```

Note: JSONPlaceholder simulates write operations. POST, PUT, PATCH, and DELETE requests do not persist changes to a real database.

## Repository

GitHub: https://github.com/kiranmankar/api-test-automation

---

**Author:** Kiran Mankar  
**Project:** API Test Automation Framework  
**Language:** Java