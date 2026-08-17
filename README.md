# RELX Senior QA Engineer Interview Framework

A hands-on Java automation project for the [Automation Exercise](https://www.automationexercise.com/) e-commerce application. It demonstrates Selenium, Cucumber BDD, REST Assured, JUnit 5, and a practical Playwright migration example—the core technologies requested for the RELX interview.

## What this project demonstrates

- A complete UI purchase journey using **Java + Selenium + Cucumber**
- API-driven test-data setup and cleanup using **REST Assured**
- Independent API contract/business validation
- Page Object Model with reusable browser and wait utilities
- Scenario-scoped dependency injection using PicoContainer
- Cross-browser, headless, remote, tagged, and CI execution
- Failure screenshots embedded in Cucumber/Allure results
- A small equivalent **Playwright Java** test for migration discussion
- Postman collection and environment for manual API exploration
- Interview talk track, scenario questions, and test strategy

## Architecture

```text
Feature files (business behavior)
        |
Step definitions (orchestration and assertions)
        |
        +-----------------------+
        |                       |
Page objects                API client
(UI behavior/locators)      (setup, cleanup, validation)
        |                       |
DriverFactory + waits       REST Assured
        |
Selenium WebDriver

Hooks surround each scenario with browser lifecycle,
failure evidence, and deterministic data cleanup.
```

### Project layout

```text
Interview/
├── .github/workflows/automation.yml       CI example
├── docs/
│   ├── INTERVIEW_GUIDE.md                  10-minute talk track and Q&A
│   └── TEST_STRATEGY.md                    Scope, risks, gates, metrics
├── postman/                                Importable API collection/environment
├── src/test/java/com/interview/
│   ├── api/                                REST Assured service client
│   ├── config/                             Layered runtime configuration
│   ├── context/                            Scenario-scoped shared state
│   ├── driver/                             Thread-safe WebDriver lifecycle
│   ├── hooks/                              Cucumber before/after behavior
│   ├── model/                              Immutable test data
│   ├── pages/                              Page Object Model
│   ├── playwright/                         Migration proof of concept
│   ├── runner/                             JUnit Platform Cucumber suite
│   ├── steps/                              BDD bindings and assertions
│   └── utils/                              Explicit wait helpers
├── src/test/resources/
│   ├── config/config.properties            Defaults
│   ├── features/api/                       API features
│   ├── features/ui/                        UI features
│   ├── junit-platform.properties           Cucumber plugins/tags
│   └── logback-test.xml                    Console logging
├── pom.xml
├── run-demo.bat
├── run-playwright-example.bat
└── run-regression.bat
```

## Execution flow

The `@demo` scenario uses this flow:

1. Cucumber reads `purchase.feature` and creates scenario-scoped step objects.
2. The `@ui` before hook starts a configured WebDriver.
3. REST Assured creates a unique customer through the application API.
4. Selenium opens the website and logs in using that customer.
5. Selenium searches for **Blue Top**, adds it to the cart, and validates its price.
6. Selenium validates checkout address data and submits synthetic payment details.
7. JUnit assertions verify the order-confirmation business outcome.
8. If a step fails, the after hook embeds a screenshot in the report.
9. The browser closes and REST Assured deletes the temporary account.
10. Cucumber writes console, HTML, JSON, JUnit XML, and Allure result output.

The API is intentionally used for prerequisites and cleanup. This keeps the UI test focused, fast, repeatable, and independent while demonstrating both required automation areas.

## Prerequisites for Windows

Install these before the interview:

1. **JDK 17** (Temurin or Oracle) and set `JAVA_HOME`.
2. **Apache Maven 3.9+** and add its `bin` folder to `PATH`.
3. Current **Google Chrome**; Firefox and Edge are optional.
4. **IntelliJ IDEA** or Eclipse with Maven support.
5. Git is optional but recommended.

Verify the setup in Command Prompt:

```bat
java -version
javac -version
mvn -version
where chrome
```

Expected: Java/Javac report version 17, Maven uses that Java installation, and Chrome is installed. WebDriverManager downloads the matching driver automatically on the first run, so internet access is needed.

## Put the project in `D:\Interview`

Extract or copy this project so that `pom.xml` is located at:

```text
D:\Interview\pom.xml
```

Then open `D:\Interview` as a Maven project in IntelliJ:

1. **File → Open → `D:\Interview`**.
2. Select **Trust Project** if prompted.
3. Confirm Project SDK is Java 17.
4. Allow Maven to download and index dependencies.
5. Enable the bundled Cucumber support if the IDE offers it.

Do one practice run at least a day before the interview; dependency and browser downloads should never happen during the live demonstration.

## Run the interview demonstration

The easiest option:

```bat
cd /d D:\Interview
run-demo.bat
```

Equivalent Maven command:

```bat
mvn clean test -Dcucumber.filter.tags="@demo" -Dbrowser=chrome -Dheadless=false
```

After execution, open:

```text
target\cucumber-reports\cucumber.html
```

## Common execution commands

```bat
:: Visible Chrome smoke demonstration
mvn clean test -Dcucumber.filter.tags="@demo" -Dbrowser=chrome -Dheadless=false

:: All API tests (does not start a browser)
mvn clean test -Dcucumber.filter.tags="@api"

:: Smoke and regression in headless Chrome
mvn clean test -Dcucumber.filter.tags="@smoke or @regression" -Dheadless=true

:: Firefox
mvn clean test -Dcucumber.filter.tags="@ui" -Dbrowser=firefox

:: Edge
mvn clean test -Dcucumber.filter.tags="@ui" -Dbrowser=edge

:: Remote Selenium Grid
mvn clean test -Dcucumber.filter.tags="@ui" -Dremote.url=http://localhost:4444/wd/hub

:: Playwright migration example (kept outside the default Cucumber run)
mvn -Dtest=PlaywrightMigrationExample test

:: Generate and open Allure report (Allure CLI/plugin support required)
mvn allure:serve
```

## Configuration precedence

Runtime configuration is resolved in this order:

1. JVM property, such as `-Dheadless=true`
2. Environment variable, such as `HEADLESS=true` or `BASE_URL=...`
3. Default in `src/test/resources/config/config.properties`

| Property | Default | Purpose |
|---|---|---|
| `base.url` | Automation Exercise | UI environment |
| `api.base.url` | `/api` endpoint | API environment |
| `browser` | `chrome` | `chrome`, `firefox`, or `edge` |
| `headless` | `false` | Show or hide the browser |
| `explicit.wait.seconds` | `15` | Condition wait timeout |
| `page.load.timeout.seconds` | `30` | Browser page timeout |
| `remote.url` | blank | Optional Selenium Grid URL |
| `screenshot.on.failure` | `true` | Attach evidence on failure |
| `block.ads` | `true` | Block known Google ad hosts in Chrome |

Do not commit production credentials. Supply secrets through an approved secret manager or CI environment variables.

## Framework design decisions

### Cucumber BDD

Feature files describe behavior, not implementation details. Tags separate smoke, regression, API, UI, demo, and work-in-progress tests. Step definitions should remain thin and delegate browser behavior to page objects or service behavior to API clients.

### Page Object Model

Each page object owns its locators and user-level actions. Tests do not directly manipulate WebDriver elements. This reduces duplication and makes UI changes local to one class.

### Wait strategy

Implicit wait is deliberately set to zero. `WaitUtils` applies explicit waits to visible, clickable, URL, and page-ready conditions. The project contains no `Thread.sleep()`, because fixed delays are slow and unreliable.

### Driver lifecycle and parallel readiness

`DriverFactory` uses `ThreadLocal<WebDriver>`. This prevents scenarios from sharing a browser when parallel execution is enabled later. Creation and cleanup happen in tagged Cucumber hooks.

Parallel execution is disabled for the live demonstration to maximize predictability. To enable it after confirming test-data isolation, add these properties to `junit-platform.properties`:

```properties
cucumber.execution.parallel.enabled=true
cucumber.execution.parallel.config.strategy=fixed
cucumber.execution.parallel.config.fixed.parallelism=2
```

### Test data

Every demo run generates a timestamped synthetic email. The account is created using an API call and deleted in the after hook, including after most UI failures. Scenario state lives in `TestContext`, provided through PicoContainer rather than static global variables.

### Assertions

Assertions validate meaningful outcomes: authenticated identity, selected product, exact price, checkout address, API business code, nonempty product data, and order confirmation. A visible element alone is not always sufficient proof of correct behavior.

### Reporting and diagnostics

The default run produces:

- `target/cucumber-reports/cucumber.html`
- `target/cucumber-reports/cucumber.json`
- `target/cucumber-reports/cucumber.xml`
- `allure-results/`
- Console logs through Logback
- PNG screenshots embedded in the scenario on UI failure

### API automation

REST Assured centralizes endpoint calls in `AutomationExerciseApiClient`; Cucumber steps contain assertions. Both HTTP transport status and the application's `responseCode` are checked because an HTTP 200 can still contain a business failure.

The `postman` directory provides a small collection for interactive exploration. It is supplementary; the maintainable automated API regression is written in Java and Cucumber.

### Selenium-to-Playwright migration

`PlaywrightMigrationExample` implements a product-search assertion using Playwright Java. It demonstrates:

- Built-in auto-waiting
- Browser/context/page lifecycle
- Locator-based actions
- Web-first assertions
- How a Selenium business flow can be migrated incrementally

For a real migration, keep framework-agnostic feature language, introduce Playwright page/component objects, run old and new implementations in parallel, compare stability and coverage, then retire Selenium modules incrementally.

## CI/CD approach

The GitHub Actions example installs Java 17, uses Maven dependency caching, runs tagged tests headlessly, and preserves reports even when tests fail. In a corporate pipeline, add:

- Approved artifact repositories and locked dependency versions
- Credentials from a secret store
- Container or cloud browser execution
- Report publishing and trend dashboards
- Pull-request smoke gates and scheduled cross-browser regression
- Quarantine governance with an owner and expiration date

## Extending the framework

To add a UI scenario:

1. Add behavior to a `.feature` file.
2. Reuse or add step definitions.
3. Put selectors and UI behavior in a page/component object.
4. Add stable business assertions.
5. Assign appropriate tags and test in isolation.

To add an API scenario:

1. Add the endpoint method to `AutomationExerciseApiClient`.
2. Add API steps and validate status, schema, and business response.
3. Add an `@api` scenario and suitable regression tags.

## Troubleshooting

### Java or Maven is not recognized

Confirm `JAVA_HOME` points to a JDK 17 directory and both `%JAVA_HOME%\bin` and Maven's `bin` directory are on `PATH`. Restart the terminal and IntelliJ after changing environment variables.

### Browser fails to start

Update Chrome, close orphaned browser processes, and rerun while connected to the internet so WebDriverManager can resolve the driver. Corporate proxies may require Maven/proxy configuration.

### Website ads or overlays interfere

Run the test once before the interview. Do not add blind sleeps. If a new overlay is reproducible, create a conditional component-level handler and document why it is required.

### Public application is unavailable

Confirm the URL in a normal browser. Explain that environment health is separate from product behavior, preserve the failure evidence, and use the already-generated successful report as backup. Never falsely report an environment outage as a product defect.

### Playwright browser is missing

Run the Playwright example once before the interview; its first execution may install browser assets. If needed, use Playwright's documented browser installation process for the dependency version in `pom.xml`.

## Live interview checklist

- Laptop and charger ready; notifications and sleep mode disabled
- Java, Maven, Chrome, and IDE verified
- Project opens without unresolved imports
- `run-demo.bat` passes twice from a clean command prompt
- Feature, page object, steps, hooks, API client, and report tabs already open
- Browser zoom at 100%; IDE font large enough to share
- Successful HTML report retained as a backup
- Personal or employer secrets absent from files and terminal history
- Be ready to change a locator, add an assertion, or create a small scenario live

See [docs/INTERVIEW_GUIDE.md](docs/INTERVIEW_GUIDE.md) for the exact presentation script and [docs/TEST_STRATEGY.md](docs/TEST_STRATEGY.md) for senior-level quality strategy talking points.

## Important disclaimer

This project targets a public practice application. Its UI and API can change without notice. Test card data and generated users are synthetic. Do not use real personal, payment, or employer information.
