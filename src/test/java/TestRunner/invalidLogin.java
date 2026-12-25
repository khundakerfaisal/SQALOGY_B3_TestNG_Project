package TestRunner;

import BasePage.Setup;
import Pages.loginPages;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class invalidLogin extends Setup {
    @Test(groups={"smoke"},description = "Login with invalid credential")
    public void invalidLogin() throws InterruptedException, IOException {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPages loginPages=new loginPages(driver);
        loginPages.enterLogin("1234","123454",node);
        Thread.sleep(2000);

        String ExpectedResult=driver.findElement(By.tagName("p")).getText();
        String ActualResult="Invalid credentials";
        Assert.assertEquals(ExpectedResult,ActualResult);
        Thread.sleep(2000);

    }

}
