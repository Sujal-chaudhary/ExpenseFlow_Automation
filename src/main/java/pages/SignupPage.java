package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignupPage extends BasePage {

    private final By nameField = By.name("name");
    private final By emailField = By.name("email");
    private final By passwordField = By.name("password");

    private final By registerButton =
            By.xpath("//button[normalize-space()='Create Account']");

    private final By signUpErrorMessage =
            By.xpath("//*[normalize-space()='account already exist']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        type(nameField, name);
    }

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickRegister() {
        click(registerButton);
    }

    public void register(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
        clickRegister();
    }

    public String handleSignupAlert() {
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertMessage = alert.getText();
        alert.accept();
        return alertMessage;
    }

    public String getSignUpErrorMessage() {
        return waitForVisibility(signUpErrorMessage).getText();
    }
}