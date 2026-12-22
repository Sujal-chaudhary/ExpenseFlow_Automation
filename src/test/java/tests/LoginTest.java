//for Login test scenarios and assertions, it manages test lifecycle thrugh baeTest

package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {

        return new Object[][] {
                {"hellosujal004@gmail.com", "123456789", true},
                {"wrong@example.com", "Valid@123", false},
                {"valid@example.com", "Wrong@123", false},
                {"wrong@example.com", "Wrong@123", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginWithMultipleCredentials(
            String email,
            String password,
            boolean expectedResult
    ) {

        driver.get("https://expenseflow-frontend-kyjq.onrender.com");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(email, password);

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertEquals(
                dashboardPage.isDashboardDisplayed(),
                expectedResult
        );
    }

    //+ve login test
    @Test
    public void verifyLogin(){
        driver.get("https://expenseflow-frontend-kyjq.onrender.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "hellosujal004@gmail.com",
                "123456789"
        );

        //for assertion to verify the login
        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "login failed: Dashboard was not dispalyed"
        );
    }

    //-ve login test
    @Test
    public void verifyLoginWithInvalidCredentials() {

        driver.get("https://expenseflow-frontend-kyjq.onrender.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "wrong@example.com",
                "wrongpassword"
        );

        //this is how we identify error element using its acutal HTml
        String actualMessage = loginPage.getLoginErrorMessage();

        //we have use assertEquals() because we have to verify the exact error msg , not just wheater element exist or not.
        Assert.assertEquals(
                actualMessage,
                "invalid email or password",
                "Expected login error message was not displayed"
        );
    }

    @Test
    public void verifyLogout() {

        driver.get("https://expenseflow-frontend-kyjq.onrender.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "hellosujal004@gmail.com",
                "123456789"
        );

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Login failed: Dashboard was not displayed"
        );

        dashboardPage.clickLogout();

        Assert.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Logout failed: User was not redirected to login page"
        );
    }

}
