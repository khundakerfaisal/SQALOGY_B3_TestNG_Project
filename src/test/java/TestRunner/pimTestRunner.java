package TestRunner;

import BasePage.Setup;
import Pages.PimPages;
import Pages.loginPages;
import UtilityFolder.utilityPages;
import com.aventstack.extentreports.ExtentTest;
import com.github.javafaker.Faker;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class pimTestRunner extends Setup {

    @Test(priority = 1,description = "Enter login pages")
    public void loginWithValidCred() throws InterruptedException, IOException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test=extent.createTest("user login successfully");
        ExtentTest node=test.createNode("User Login Entry form");
        loginPages loginPages=new loginPages(driver);
//        String username=System.getProperty("username");
//        String password=System.getProperty("password");
//        loginPages.enterLogin(username,password);
        loginPages.enterLogin("Admin","admin123",node);
        Thread.sleep(2000);

        String ExpectedResult=driver.findElement(By.tagName("h6")).getText();
        String ActualResult="Dashboard";
        Assert.assertEquals(ExpectedResult,ActualResult);
        node.pass("User successfullu login");
        Thread.sleep(2000);

    }

    @Test(priority = 2,description = "Create New User")

    public void inputPimInfo() throws InterruptedException, IOException, ParseException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        ExtentTest node=test.createNode("Create new employee");
        PimPages pimPages=new PimPages(driver);

        Faker faker=new Faker();
        String firstName=faker.name().firstName();
        String middleName=faker.name().nameWithMiddle();
        String lastName=faker.name().lastName();
        String userName=faker.name().username();
        String password="Aa@123456";
        String confirmPassword="Aa@123456";


        pimPages.inputPimData(node,firstName,middleName,lastName,userName,password,confirmPassword);
        Thread.sleep(4000);
        node.pass("User successfully create in portal");
        utilityPages.saveEmployeeInfo(userName,password);
        Thread.sleep(4000);
    }
}
