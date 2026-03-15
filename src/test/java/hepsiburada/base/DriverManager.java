package hepsiburada.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    public static WebDriver driver;


    // Web Drivers:
    // Chrome: 1
    // Edge: 2
    // Firefox: 3

    public void drivers(int browser, String environment) {
        switch (browser) {
            case 1:
                driver = new ChromeDriver();
                break;
            case 2:
                driver = new EdgeDriver();
                break;
            case 3:
                driver = new FirefoxDriver();
                break;
            default:
                driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        switch (environment) {
            case "Test":
                driver.get("https://www.hepsiburada.com");
                break;
            case "Pre-Prod":
                driver.get("https://www.hepsiburada.com");
                break;
            case "Prod":
                driver.get("https://www.hepsiburada.com");
                break;
            default:
                driver.get("https://www.hepsiburada.com");
        }

    }
}