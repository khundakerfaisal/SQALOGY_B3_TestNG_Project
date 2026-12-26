package TestRunner;

import BasePage.Setup;
import Pages.loginPages;
import com.aventstack.extentreports.ExtentTest;
import org.testng.annotations.Test;

import java.io.IOException;

public class cliBasedLogin extends Setup {

    @Test
    public void loginWithCLI() throws InterruptedException, IOException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test=extent.createTest("user login successfully");
        ExtentTest node=test.createNode("User Login Entry form");
        loginPages loginPages=new loginPages(driver);
        String username=System.getProperty("username");
        String password=System.getProperty("password");

        loginPages.enterLogin(username,password,node);
    }
}
