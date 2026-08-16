package com.interview.pages;

import org.openqa.selenium.By;

public class ProductsPage extends BasePage {
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By searchTitle = By.xpath("//h2[contains(.,'Searched Products')]");
    private final By continueShopping = By.cssSelector("button[data-dismiss='modal']");

    public void searchFor(String productName) {
        type(searchInput, productName);
        click(searchButton);
    }

    public boolean searchResultsAreVisible() { return displayed(searchTitle); }

    public void addProductToCart(String productName) {
        By addButton = By.xpath("(//div[contains(@class,'productinfo')][.//p[normalize-space()='" +
                productName + "']]//a[contains(@class,'add-to-cart')])[1]");
        jsClick(addButton);
    }

    public void continueShopping() { click(continueShopping); }
}

