package com.interview.pages;

import com.interview.config.ConfigManager;
import com.interview.utils.WaitUtils;
import org.openqa.selenium.By;

public class CartPage extends BasePage {
    private final By checkoutButton = By.cssSelector("a.check_out");

    public void open() {
        logger.debug("Opening the shopping cart page");
        driver.get(ConfigManager.get("base.url") + "/view_cart");
        WaitUtils.pageReady();
        logger.debug("Shopping cart page loaded");
    }

    public boolean containsProduct(String productName) {
        boolean present = displayed(By.xpath("//td[contains(@class,'cart_description')]//a[normalize-space()='" +
                productName + "']"));
        logger.debug("Product '{}' present in cart: {}", productName, present);
        return present;
    }

    public String priceFor(String productName) {
        String price = text(By.xpath("//tr[.//a[normalize-space()='" + productName +
                "']]//td[contains(@class,'cart_price')]/p"));
        logger.debug("Read cart price for product '{}'", productName);
        return price;
    }

    public void proceedToCheckout() {
        logger.debug("Proceeding from the cart to checkout");
        click(checkoutButton);
    }
}
