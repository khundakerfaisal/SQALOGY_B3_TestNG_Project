package Pages;

import UtilityFolder.utilityPages;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.util.List;

public class loginPages {
    WebDriver driver;
    @FindBy(name ="username")
    WebElement inputUserName;

    @FindBy(xpath = "//input[@type=\"password\"]")
    WebElement inputPassword;

    @FindBy(className = "oxd-button")
    List<WebElement> submitButton;

    public loginPages(WebDriver driver){
        this.driver=driver;

        PageFactory.initElements(driver,this);

    }

    public void enterLogin(String userName, String Password, ExtentTest node) throws InterruptedException, IOException {
        inputUserName.sendKeys(userName);
        node.info("User name is string");
        node.pass("User input successfully");
        utilityPages.getScreenShot(driver,"User input successfully",node);
        Thread.sleep(2000);

        inputPassword.sendKeys(Password);
        node.info("Password input Uper and lower case combination");
        node.pass("password input successfully");
        utilityPages.getScreenShot(driver,"Password input successfully",node);
        Thread.sleep(2000);

        submitButton.get(0).click();
        node.pass("submit button click successfully");
        utilityPages.getScreenShot(driver,"submit button click successfully",node);
        Thread.sleep(2000);
    }



}
