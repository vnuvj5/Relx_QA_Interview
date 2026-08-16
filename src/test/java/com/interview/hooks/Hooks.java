package com.interview.hooks;

import com.interview.config.ConfigManager;
import com.interview.context.TestContext;
import com.interview.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {
    private final TestContext context;

    public Hooks(TestContext context) { this.context = context; }

    @Before("@ui")
    public void startBrowser() { DriverFactory.createDriver(); }

    @After("@ui")
    public void stopBrowser(Scenario scenario) {
        try {
            if (scenario.isFailed() && ConfigManager.getBoolean("screenshot.on.failure")) {
                byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure - " + scenario.getName());
            }
        } finally {
            DriverFactory.quitDriver();
            cleanupAccount();
        }
    }

    @After("@api and not @ui")
    public void cleanUpApiScenario() { cleanupAccount(); }

    private void cleanupAccount() {
        if (context.accountCreated() && context.user() != null) {
            context.api().deleteAccount(context.user());
            context.accountCreated(false);
        }
    }
}

