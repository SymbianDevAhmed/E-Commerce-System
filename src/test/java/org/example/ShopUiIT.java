package org.example;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ShopUiIT {

    @Test
    void showsLaptopDiscountedPriceAfterLoadingProducts() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://127.0.0.1:8080/shop");
            driver.findElement(By.id("load-products")).click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement laptop = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("product-1"))
            );

            String laptopText = laptop.getText();
            assertTrue(
                    laptopText.startsWith("Laptop | Final price: 27000.00 |"),
                    () -> "Unexpected Laptop row: " + laptopText
            );
        } finally {
            driver.quit();
        }
    }

    @Test
    void loadsThreeProductsAfterClickingButton() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://127.0.0.1:8080/shop");

            By productRows = By.cssSelector("#product-list > li");
            assertEquals(0, driver.findElements(productRows).size(),
                    "The list should be empty before clicking Load products");

            driver.findElement(By.id("load-products")).click();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.textToBe(
                    By.id("catalogue-status"), "3 products loaded."
            ));

            assertEquals(3, driver.findElements(productRows).size(),
                    "The catalogue should display the three test products");
        } finally {
            driver.quit();
        }
    }

    @Test
    void reloadingProductsDoesNotDuplicateRows() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://127.0.0.1:8080/shop");

            By loadButton = By.id("load-products");
            By status = By.id("catalogue-status");
            By productRows = By.cssSelector("#product-list > li");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            driver.findElement(loadButton).click();
            wait.until(ExpectedConditions.textToBe(status, "3 products loaded."));
            int firstLoadCount = driver.findElements(productRows).size();

            wait.until(ExpectedConditions.elementToBeClickable(loadButton)).click();
            wait.until(ExpectedConditions.textToBe(status, "3 products loaded."));

            assertEquals(firstLoadCount, driver.findElements(productRows).size(),
                    "Reloading should not duplicate product rows");
        } finally {
            driver.quit();
        }
    }

    @Test
    void showsOrdersForTheSelectedCustomer() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("http://127.0.0.1:8080/shop");

            By customerPicker = By.id("customer-id");
            By loadOrders = By.id("load-orders");
            By orderRows = By.cssSelector("#order-list > li");
            By ahmedOrder = By.id("order-1");
            By nadaOrder = By.id("order-2");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            new Select(driver.findElement(customerPicker)).selectByValue("1");
            driver.findElement(loadOrders).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(ahmedOrder));

            assertTrue(driver.findElements(nadaOrder).isEmpty(),
                    "Nada's order should not appear in Ahmed's history");

            WebElement customerDropdown =
                    wait.until(ExpectedConditions.elementToBeClickable(customerPicker));
            new Select(customerDropdown).selectByValue("2");

            assertTrue(driver.findElements(orderRows).isEmpty(),
                    "Changing the customer should clear the displayed orders");

            driver.findElement(loadOrders).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(nadaOrder));

            assertTrue(driver.findElements(ahmedOrder).isEmpty(),
                    "Ahmed's order should not appear in Nada's history");
        } finally {
            driver.quit();
        }
    }
}