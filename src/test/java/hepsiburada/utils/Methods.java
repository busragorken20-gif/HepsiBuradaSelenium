package hepsiburada.utils;

import hepsiburada.base.DriverManager;
import org.openqa.selenium.*;

public class Methods extends DriverManager {

    // Elemente tıklama methodu
    public void clickElement(By locator) {
        try {
            driver.findElement(locator).click();
        } catch (Exception e) {
            throw new RuntimeException("clickElement başarısız: " + e.getMessage());
        }
    }

    // Input girişi yaptırır
    public void sendKey(By locator, String value) {
        // Retry Yapısı - Dinamik sayfa yapısı olduğu için searc alanı açıldığında yeniden elementi tanımlayıp işlem yapar
        int attempts = 0;
        while (attempts < 3) {
            try {

                WebElement element = driver.findElement(locator);
                element.sendKeys(value);
                element.sendKeys(Keys.ENTER);

                break;

            } catch (StaleElementReferenceException e) {

                attempts++;

            }
        }
    }

}