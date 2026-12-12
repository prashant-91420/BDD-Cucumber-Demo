package hooks;

import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Owns the WebDriver lifecycle for every scenario.
 *
 * Step definitions must not create their own driver - they should use
 * {@link #getDriver()}. This guarantees a single browser per scenario and
 * exactly one quit() in the @After hook.
 */
public class Hooks {

    private static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialised. The @Before hook must run before any step.");
        }
        return driver;
    }

    @Before(order = 0)
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        // Run with -Dheadless=true for CI / machines without a display.
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");

        // Selenium 4.x resolves the matching chromedriver automatically
        // via Selenium Manager, so no WebDriverManager setup is required.
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {

        try {
            if (scenario.isFailed() && driver instanceof TakesScreenshot screenshot) {
                scenario.attach(
                        screenshot.getScreenshotAs(OutputType.BYTES),
                        "image/png",
                        "Failure screenshot - " + scenario.getName());
            }
        } finally {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        }
    }
}
