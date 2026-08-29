package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {

    protected WebDriver driver;

    public void setup() {

        ChromeOptions options = new ChromeOptions();

        options.setExperimentalOption(
                "debuggerAddress",
                "127.0.0.1:9222"
        );

        driver = new ChromeDriver(options);

        System.out.println("CONNECTED TO CHROME");
        System.out.println("URL: " + driver.getCurrentUrl());
    }

    public void tearDown() {
        // Keep Chrome open
    }
}