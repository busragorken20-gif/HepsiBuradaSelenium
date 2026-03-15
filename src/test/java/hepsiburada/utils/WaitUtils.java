package hepsiburada.utils;

import hepsiburada.base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils extends DriverManager {
    // Sayfanın yüklenmesi için bekleme
    public WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Elementin DOM'a yüklenmesi. Görünür olmasını beklemez
    public WebElement waitForPresence(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Elementin hem DOM'a eklenmesi hem de görünür olmasını bekler
    public WebElement waitForVisible(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Elementin hem DOM'da olması hem görünür olması hem de tıklanabilir olmasını bekler
    public WebElement waitForClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }
}