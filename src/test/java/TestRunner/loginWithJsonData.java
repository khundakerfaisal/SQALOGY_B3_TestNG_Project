package TestRunner;

import BasePage.Setup;
import Pages.loginPages;
import UtilityFolder.utilityPages;
import com.aventstack.extentreports.ExtentTest;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class loginWithJsonData extends Setup {

    @Test(description = "Enter login pages")
    public void loginWithValidCred() throws InterruptedException, IOException, ParseException {

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test = extent.createTest("user login successfully");
        ExtentTest node = test.createNode("Employee Login successfully");
        loginPages loginPages = new loginPages(driver);

        String userName = utilityPages.getEmployee().get("UserName").toString();
        String password = utilityPages.getEmployee().get("Password").toString();

        loginPages.enterLogin(userName, password, node);
        Thread.sleep(2000);

        String ExpectedResult = driver.findElement(By.tagName("h6")).getText();
        String ActualResult = "Dashboard";
        Assert.assertEquals(ExpectedResult, ActualResult);
        Thread.sleep(2000);
    }

}
