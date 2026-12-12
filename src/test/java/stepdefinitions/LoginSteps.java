package stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    // Locators
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By pageTitle = By.className("title");

    private WebDriver driver() {
        return Hooks.getDriver();
    }

    private WebDriverWait waitFor() {
        return new WebDriverWait(driver(), TIMEOUT);
    }

    private WebElement visible(By locator) {
        return waitFor().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @Given("user is on the SauceDemo login page")
    public void user_is_on_login_page() {
        driver().get(BASE_URL);
        visible(loginButton);
    }

    @When("user enters username {string}")
    public void user_enters_username(String user) {
        WebElement field = visible(username);
        field.clear();
        field.sendKeys(user);
    }

    @When("user enters password {string}")
    public void user_enters_password(String pass) {
        WebElement field = visible(password);
        field.clear();
        field.sendKeys(pass);
    }

    @When("user clicks on login button")
    public void user_clicks_login_button() {
        waitFor().until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Then("user should navigate to inventory page")
    public void user_should_navigate_inventory_page() {
        waitFor().until(ExpectedConditions.urlContains("inventory.html"));

        assertTrue(driver().getCurrentUrl().contains("inventory.html"),
                "User did not navigate to inventory page. Current URL: " + driver().getCurrentUrl());
    }

    @Then("page title should be {string}")
    public void page_title_should_be(String expectedTitle) {
        String actualTitle = visible(pageTitle).getText().trim();

        assertEquals(expectedTitle, actualTitle, "Unexpected page title");
    }

    @Then("error message should be displayed")
    public void error_message_should_be_displayed() {
        assertTrue(visible(errorMessage).isDisplayed(), "Error message is not displayed");
    }

    /**
     * SauceDemo prefixes every validation message with "Epic sadface: ",
     * so the expected text is matched as a substring rather than an exact value.
     */
    @Then("error message should display {string}")
    public void error_message_should_display(String expectedMessage) {
        String actualMessage = visible(errorMessage).getText().trim();

        assertTrue(actualMessage.contains(expectedMessage),
                "Expected error message to contain \"" + expectedMessage + "\" but was \"" + actualMessage + "\"");
    }
}
