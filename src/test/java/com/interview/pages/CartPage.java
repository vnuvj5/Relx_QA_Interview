package com.interview.pages;

import com.interview.config.ConfigManager;
import com.interview.utils.WaitUtils;
import org.openqa.selenium.By;

public class CartPage extends BasePage {
    private final By checkoutButton = By.cssSelector("a.check_out");

    public void open() {
        driver.get(ConfigManager.get("base.url") + "/view_cart");
        WaitUtils.pageReady();
    }

    public boolean containsProduct(String productName) {
        return displayed(By.xpath("//td[contains(@class,'cart_description')]//a[normalize-space()='" +
                productName + "']"));
    }

    public String priceFor(String productName) {
        return text(By.xpath("//tr[.//a[normalize-space()='" + productName + "']]//td[contains(@class,'cart_price')]/p"));
    }

    public void proceedToCheckout() { click(checkoutButton); }
}

