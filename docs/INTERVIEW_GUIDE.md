# Interview Demonstration Guide

## Ten-minute walkthrough

1. **Business objective (45 seconds):** Validate the highest-value customer path: account, login, search, cart, checkout, and confirmation.
2. **Architecture (90 seconds):** Show the feature, steps, page objects, utilities, API client, hooks, and runner packages.
3. **BDD test (60 seconds):** Open `purchase.feature`; explain that it is readable by business, QA, and engineering.
4. **Implementation (2 minutes):** Show one step definition and one page object. Point out separation of behavior from locators.
5. **Reliability (60 seconds):** Explain explicit waits, unique users, API setup/cleanup, screenshots, configuration, and isolated scenario state.
6. **Execution (2 minutes):** Run `run-demo.bat` or the `@demo` Maven command and narrate the browser flow.
7. **Evidence (45 seconds):** Open the Cucumber HTML report and show the passed steps.
8. **Migration (60 seconds):** Open `PlaywrightMigrationExample`; compare auto-waiting and locator style with Selenium.
9. **Scale (45 seconds):** Mention tags, parallel-safe ThreadLocal drivers, remote execution, headless CI, and API coverage.

## Suggested opening statement

“I created a hybrid BDD automation framework for a public e-commerce application. Selenium covers the customer-facing workflow, REST Assured creates and cleans test data and validates APIs, and Cucumber provides executable business specifications. The design keeps test intent, UI locators, driver management, and test data separate. I also included an equivalent Playwright example to demonstrate a practical migration path.”

## Questions you should be ready to answer

- **Why Page Object Model?** It centralizes UI behavior and locators, reduces duplication, and limits the impact of UI changes.
- **Why API setup?** It is faster and more reliable than creating prerequisites through the UI, while the test still validates the required UI journey.
- **Why no implicit wait?** Mixing implicit and explicit waits produces unpredictable timeout behavior. The framework uses targeted explicit waits.
- **Why ThreadLocal?** Each parallel scenario gets an isolated driver rather than sharing unsafe global browser state.
- **How are secrets handled?** No real secrets are committed. Runtime values can come from environment variables or JVM properties.
- **How would you reduce flaky tests?** Stable locators, condition-based waits, isolated data, deterministic assertions, cleanup, and failure evidence. Retry is a last resort, not a substitute for root-cause analysis.
- **How would you migrate to Playwright?** Migrate flows incrementally, create Playwright page/component objects, run both suites during transition, compare coverage and stability, then retire Selenium modules after acceptance.
- **What would you add in production?** Secret management, containerized grid/cloud browsers, service virtualization, accessibility/security gates, ownership metadata, dashboards, and test-impact selection.

## Scenario-based interview prompts

1. A test passes locally but fails in CI. Compare browser versions, viewport, network, time zone, test data, concurrency, logs, screenshots, and traces before changing the test.
2. A locator changes frequently. Prefer stable test IDs agreed with developers; otherwise select an accessible role/name or stable business attribute.
3. The suite takes two hours. Classify tests, remove duplication, shift setup to APIs, parallelize isolated tests, and run risk-based subsets per pipeline stage.
4. An API returns HTTP 200 with a business error. Validate both transport status and response contract/business status.
5. A defect is intermittent. Preserve timestamps, inputs, request IDs, browser evidence, logs, and frequency; isolate environmental and concurrency factors.

