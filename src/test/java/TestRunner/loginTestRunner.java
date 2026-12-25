package TestRunner;

import BasePage.Setup;
import Pages.loginPages;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class loginTestRunner extends Setup {
    @Test(groups = {"smoke"})
    public void loginWithValidCred() throws InterruptedException, IOException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test=extent.createTest("Login with valid information");
        loginPages lp = new loginPages(driver);
        lp.enterLogin("Admin", "admin123",node);
        Thread.sleep(2000);

        String ExpectedResult = driver.findElement(By.tagName("h6")).getText();
        String ActualResult = "Dashboard";
        Assert.assertEquals(ExpectedResult, ActualResult);
        Thread.sleep(2000);


    }
}
