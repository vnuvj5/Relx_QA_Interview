# Test Strategy

## Objective

Provide fast, maintainable confidence in the Automation Exercise customer journey and demonstrate production-minded automation practices relevant to the RELX Senior QA Engineer role.

## Test layers

| Layer | Tool | Purpose | Pipeline position |
|---|---|---|---|
| API | REST Assured/Cucumber | Contracts, business responses, test data | Every build |
| UI smoke | Selenium/Cucumber | Critical customer journey | Pull request/deployment |
| UI regression | Selenium/Cucumber | Cross-browser functional coverage | Scheduled/release |
| Migration proof | Playwright Java | Incremental replacement evaluation | On demand |
| Exploratory | Human investigation | New risks and usability | Sprint/release |

## Risks and mitigations

- Public site availability: preflight health checks and concise failure evidence.
- Shared data: unique timestamped accounts and cleanup.
- UI timing: explicit condition-based waits and no hard sleeps.
- Browser differences: configuration-driven Chrome, Firefox, and Edge runs.
- False confidence: assert business outcomes, not only element presence.
- Sensitive information: use synthetic users and test card data only.

## Entry criteria

- Target environment is reachable.
- Supported browser is installed.
- Java 17 and Maven 3.9+ are available.
- Required API endpoints accept test traffic.

## Exit criteria

- Critical smoke scenario passes.
- No unresolved critical or high-severity defects.
- Reports and failure evidence are published.
- Any accepted failures have owners and documented risk.

## Metrics

- Critical-path pass rate
- Failure cause distribution: product, test, environment, data
- Execution duration and trend
- Defect detection and escape rate
- Flaky-test rate (pass after unchanged rerun)
- Automation coverage by business risk, not raw test count

