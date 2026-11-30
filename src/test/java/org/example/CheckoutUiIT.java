package org.example;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CheckoutUiIT {

    @Test
    void placesOrderAndUpdatesHistoryAndStock() {
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("http://127.0.0.1:8080/shop");

            By loadProducts = By.id("load-products");
            By tShirt = By.id("product-3");

            driver.findElement(loadProducts).click();
            String productRow = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(tShirt)
            ).getText();

            String stockLabel = " | Stock: ";
            int stockStart = productRow.lastIndexOf(stockLabel) + stockLabel.length();
            int stockBefore = Integer.parseInt(productRow.substring(stockStart));
            assertTrue(stockBefore > 0, "The test needs at least one T-Shirt in stock");

            new Select(driver.findElement(By.id("checkout-customer-id")))
                    .selectByValue("1");
            driver.findElement(By.id("checkout-product-id")).sendKeys("3");
            driver.findElement(By.id("place-order")).click();

            By checkoutStatus = By.id("checkout-status");
            wait.until(ExpectedConditions.elementToBeClickable(By.id("place-order")));
            String confirmation = driver.findElement(checkoutStatus).getText();

            Matcher order = Pattern.compile(
                    "Order #(\\d+) placed\\. Status: PENDING\\. Total: 425\\.00\\."
            ).matcher(confirmation);
            assertTrue(order.matches(), () -> "Unexpected checkout result: " + confirmation);

            new Select(driver.findElement(By.id("customer-id"))).selectByValue("1");
            driver.findElement(By.id("load-orders")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("order-" + order.group(1))
            ));

            wait.until(ExpectedConditions.elementToBeClickable(loadProducts)).click();
            String expectedRow = productRow.substring(0, stockStart) + (stockBefore - 1);
            wait.until(ExpectedConditions.textToBe(tShirt, expectedRow));
        } finally {
            driver.quit();
        }
    }

    @Test
    void rejectsOrderWhenQuantityExceedsStock() {
        WebDriver driver = new ChromeDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("http://127.0.0.1:8080/shop");

            By loadProducts = By.id("load-products");
            By tShirt = By.id("product-3");

            driver.findElement(loadProducts).click();
            String productRow = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(tShirt)
            ).getText();

            String stockLabel = " | Stock: ";
            int stockStart = productRow.lastIndexOf(stockLabel) + stockLabel.length();
            int availableStock = Integer.parseInt(productRow.substring(stockStart));

            new Select(driver.findElement(By.id("checkout-customer-id")))
                    .selectByValue("1");
            driver.findElement(By.id("checkout-product-id")).sendKeys("3");

            var quantityInput = driver.findElement(By.id("checkout-quantity"));
            quantityInput.clear();
            quantityInput.sendKeys(String.valueOf(availableStock + 1));

            driver.findElement(By.id("place-order")).click();

            wait.until(ExpectedConditions.textToBe(
                    By.id("checkout-status"), "Insufficient stock"
            ));

            wait.until(ExpectedConditions.elementToBeClickable(loadProducts)).click();
            wait.until(ExpectedConditions.textToBe(tShirt, productRow));
        } finally {
            driver.quit();
        }
    }
}