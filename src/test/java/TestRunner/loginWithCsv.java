package TestRunner;

import BasePage.Setup;
import Pages.loginPages;
import UtilityFolder.utilityPages;
import org.testng.annotations.Test;

import java.io.IOException;

public class loginWithCsv extends Setup {

    @Test(dataProvider = "csvUserInfo",dataProviderClass = utilityPages.class)
    public void loginWithCsv(String username,String password) throws InterruptedException, IOException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPages loginPages=new loginPages(driver);
        loginPages.enterLogin(username,password,node);
        Thread.sleep(4000);
    }
}
