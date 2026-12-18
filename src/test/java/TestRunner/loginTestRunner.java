package TestRunner;

import BasePage.Setup;
import Pages.loginPages;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginTestRunner extends Setup {


    @Test(description = "Enter login pages")
    public void loginWithValidCred() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPages loginPages=new loginPages(driver);
        loginPages.enterLogin("Admin","admin123");
        Thread.sleep(2000);

        String ExpectedResult=driver.findElement(By.tagName("h6")).getText();
        String ActualResult="Dashboard";
        Assert.assertEquals(ExpectedResult,ActualResult);
        Thread.sleep(2000);

    }
}
