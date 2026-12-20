package demoqa.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public abstract class BaseTest {
    protected WebDriver driver;
    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Set HEADLESS=true to run without opening a visible browser window.
        if (Boolean.parseBoolean(System.getenv().getOrDefault("HEADLESS", "false"))) options.addArguments("--headless=new");
        options.addArguments("--window-size=1440,1000", "--disable-notifications");
        // Selenium Manager finds a compatible ChromeDriver, avoiding a manually configured path.
        driver = new ChromeDriver(options);
    }
    @AfterEach
    void tearDown() { if (driver != null) driver.quit(); }
}
