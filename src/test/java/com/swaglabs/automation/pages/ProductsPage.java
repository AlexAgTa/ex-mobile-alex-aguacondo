package com.swaglabs.automation.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProductsPage {
    private final AndroidDriver<WebElement> driver;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PRODUCTS']")
    private WebElement productsTitle;

    @AndroidFindBy(accessibility = "test-Item")
    private List<WebElement> productItems;

    public ProductsPage(AndroidDriver<WebElement> driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public String getTitle() {
        return productsTitle.getText();
    }

    public int getProductCount() {
        return productItems.size();
    }

    public boolean isTitleVisible() {
        return productsTitle.isDisplayed();
    }

    public boolean hasProducts() {
        return !productItems.isEmpty();
    }
}