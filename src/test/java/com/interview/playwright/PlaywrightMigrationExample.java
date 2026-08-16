package com.interview.playwright;

import com.interview.config.ConfigManager;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/** Equivalent Playwright example for discussing the Selenium-to-Playwright migration. */
class PlaywrightMigrationExample {
    @Test
    void productSearchUsesRoleAndLabelStyleLocators() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();
            page.navigate(ConfigManager.get("base.url") + "/products");
            page.locator("#search_product").fill("Blue Top");
            page.locator("#submit_search").click();
            assertThat(page.getByText("Searched Products")).isVisible();
            assertThat(page.getByText("Blue Top", new Page.GetByTextOptions().setExact(true)).first()).isVisible();
            browser.close();
        }
    }
}

