package TestRunner;

import BasePage.Setup;
import Pages.PimPages;
import Pages.loginPages;
import UtilityFolder.utilityPages;
import com.github.javafaker.Faker;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class pimTestRunner extends Setup {

    @Test(priority = 1,description = "Enter login pages")
    public void loginWithValidCred() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPages loginPages=new loginPages(driver);
        String username=System.getProperty("username");
        String password=System.getProperty("password");
        loginPages.enterLogin(username,password);
//        loginPages.enterLogin("Admin","admin123");
        Thread.sleep(2000);

        String ExpectedResult=driver.findElement(By.tagName("h6")).getText();
        String ActualResult="Dashboard";
        Assert.assertEquals(ExpectedResult,ActualResult);
        Thread.sleep(2000);

    }

    @Test(priority = 2,description = "Create New User")

    public void inputPimInfo() throws InterruptedException, IOException, ParseException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        PimPages pimPages=new PimPages(driver);

        Faker faker=new Faker();
        String firstName=faker.name().firstName();
        String middleName=faker.name().nameWithMiddle();
        String lastName=faker.name().lastName();
        String userName=faker.name().username();
        String password="Aa@123456";
        String confirmPassword="Aa@123456";


        pimPages.inputPimData(firstName,middleName,lastName,userName,password,confirmPassword);
        Thread.sleep(4000);
        utilityPages.saveEmployeeInfo(userName,password);
        Thread.sleep(4000);
    }
}
