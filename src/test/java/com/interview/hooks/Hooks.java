package com.interview.hooks;

import com.interview.config.ConfigManager;
import com.interview.context.TestContext;
import com.interview.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {
    private static final Logger LOGGER = LoggerFactory.getLogger(Hooks.class);

    private final TestContext context;

    public Hooks(TestContext context) { this.context = context; }

    @Before("@ui")
    public void startBrowser() {
        LOGGER.info("Starting browser for UI scenario");
        DriverFactory.createDriver();
        LOGGER.info("Browser started successfully");
    }

    @After("@ui")
    public void stopBrowser(Scenario scenario) {
        LOGGER.info("Finishing UI scenario '{}' with status {}",
                scenario.getName(), scenario.getStatus());
        try {
            if (scenario.isFailed() && ConfigManager.getBoolean("screenshot.on.failure")) {
                LOGGER.warn("Scenario '{}' failed; capturing a screenshot", scenario.getName());
                byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure - " + scenario.getName());
                LOGGER.info("Failure screenshot attached for scenario '{}'", scenario.getName());
            }
        } finally {
            LOGGER.info("Closing browser for scenario '{}'", scenario.getName());
            DriverFactory.quitDriver();
            LOGGER.info("Browser closed successfully for scenario '{}'", scenario.getName());
            cleanupAccount();
        }
    }

    @After("@api and not @ui")
    public void cleanUpApiScenario() {
        LOGGER.info("Running account cleanup after API scenario");
        cleanupAccount();
    }

    private void cleanupAccount() {
        if (context.accountCreated() && context.user() != null) {
            LOGGER.info("Deleting the customer account created by the scenario");
            var response = context.api().deleteAccount(context.user());
            LOGGER.info("Account deletion returned HTTP status {}", response.statusCode());
            context.accountCreated(false);
            LOGGER.info("Customer account cleanup completed");
        } else {
            LOGGER.debug("No customer account cleanup is required");
        }
    }
}
