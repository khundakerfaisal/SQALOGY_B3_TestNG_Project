package TestRunner;

import BasePage.Setup;
import Pages.loginPages;
import org.testng.annotations.Test;

import java.io.IOException;

public class cliBasedLogin extends Setup {

    @Test
    public void loginWithCLI() throws InterruptedException, IOException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        loginPages loginPages=new loginPages(driver);
        String username=System.getProperty("username");
        String password=System.getProperty("password");

        loginPages.enterLogin(username,password,node);
    }
}
