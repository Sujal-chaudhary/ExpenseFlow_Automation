//we write here Common reusable functionality/operations needed by pages

package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    protected WebElement waitForVisibility(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    protected void click(By locator) {
        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }
}



/*
Why do we need BasePage?
Imagine you have five pages:
- LoginPage
- DashboardPage
- ExpensePage
- IncomePage
- ProfilePage
All these pages may need common Selenium operations:
- Click an element.
- Enter text.
- Retrieve text.
- Wait until an element is visible.
- Check whether an element is displayed.

// we can use basePage like this
LoginPage loginPage = new LoginPage(driver);
the LoginPage receives the same browser session managed by BaseTest
Why not create another ChromeDriver inside BasePage?
ans :- Because we want all page objects and tests to operate on the same browser session, not open separate browsers unnecessarily.
*/