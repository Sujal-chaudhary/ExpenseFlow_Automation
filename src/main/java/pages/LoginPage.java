//it contains Login page locators and page actions, as it knows how to interact with login page


package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Locators
    private final By emailField = By.name("email");
    private final By passwordField = By.name("password");
    private final By loginButton = By.xpath("//button[normalize-space()='Login']");
    private final By loginErrorMessage =
            By.xpath("//*[normalize-space()='invalid email or password']");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Page actions
    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public String getLoginErrorMessage() {
        return waitForVisibility(loginErrorMessage).getText();
    }

    public boolean isLoginPageDisplayed(){
        try{
            return waitForVisibility(emailField).isDisplayed();
        }catch(org.openqa.selenium.TimeoutException e){
            return false;
        }
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }
}

