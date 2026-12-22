package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.SignupPage;

public class SignupTest extends BaseTest {



    @Test
    public void verifySignup() {

        driver.get("https://expenseflow-frontend-kyjq.onrender.com/signup");

        SignupPage signupPage = new SignupPage(driver);

        // Navigate to the signup page here.

        signupPage.register(
                "TestuserB",
                "TestB@example.com",
                "Testing@1234567"
        );

        String alertMessage = signupPage.handleSignupAlert();
        Assert.assertEquals(
                alertMessage,
                "user registered successfully"
        );
    }

    @Test
    public void verifySignupWithDuplicateEmail() {

        driver.get("https://expenseflow-frontend-kyjq.onrender.com/signup");

        SignupPage signupPage = new SignupPage(driver);

        signupPage.register(
                "aryan",
                "hellosujal004@gmail.com",
                "12345678"
        );

       String actualMsg = signupPage.getSignUpErrorMessage();

        Assert.assertEquals(
                 actualMsg,
                "account already exist"
        );
    }

}
