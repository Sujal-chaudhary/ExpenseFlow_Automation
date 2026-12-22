package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private final By dashboardTitle =
            By.xpath("//span[normalize-space()='ExpenseFlow']");

    private final By logoutButton =
            By.xpath("//button[.//span[normalize-space()='Logout']]");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public void clickLogout(){
        click(logoutButton);
    }

    public boolean isDashboardDisplayed() {
        try{
        return waitForVisibility(dashboardTitle).isDisplayed();
        }catch (org.openqa.selenium.TimeoutException e){
            return false;
        }
    }
}
