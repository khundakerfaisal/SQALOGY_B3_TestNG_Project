package Pages;

import UtilityFolder.utilityPages;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.util.List;

public class PimPages {
    WebDriver driver;
    @FindBy(className = "oxd-text")
    List<WebElement> pimMenuSelection;

    @FindBy(className = "oxd-button")
    List<WebElement> addButton;

    @FindBy(name = "firstName")
    WebElement inputFirstName;
    @FindBy(name = "middleName")
    WebElement inputMiddleName;

    @FindBy(name = "lastName")
    WebElement inputLastName;


    @FindBy(className = "oxd-switch-input")
    List<WebElement> switchButton;

    @FindBy(className = "oxd-input")
    List<WebElement> inputUserName;
    @FindBy(className = "oxd-input")
    List<WebElement> inputPassword;
    @FindBy(className = "oxd-input")
    List<WebElement> inputConfirmPassword;

    @FindBy(className = "oxd-button")
    List<WebElement> submitUserInfo;


    public PimPages(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public void inputPimData(ExtentTest node, String firstName, String middleName, String lastName, String userName, String password, String confirmPassword) throws InterruptedException, IOException {
        pimMenuSelection.get(1).click();
        Thread.sleep(2000);

        addButton.get(2).click();
        Thread.sleep(2000);

        inputFirstName.sendKeys(firstName);
        node.info("First name is string");
        node.pass("First name input successfully");
        utilityPages.getScreenShot(driver,"First name input successfully",node);
        Thread.sleep(2000);

        inputMiddleName.sendKeys(middleName);
        Thread.sleep(2000);

        inputLastName.sendKeys(lastName);
        Thread.sleep(2000);



        switchButton.get(0).click();
        Thread.sleep(2000);

        inputUserName.get(5).sendKeys(userName);
        node.info("Username is string");
        node.pass("Username input successfully");
        utilityPages.getScreenShot(driver,"Username input successfully",node);
        Thread.sleep(2000);

        inputPassword.get(6).sendKeys(password);
        node.info("Password is correct formation");
        node.pass("password input successfully");
        utilityPages.getScreenShot(driver,"FPassword input successfully",node);
        Thread.sleep(2000);

        inputConfirmPassword.get(7).sendKeys(confirmPassword);
        node.info("Password is correct formation");
        node.pass("password input successfully");
        utilityPages.getScreenShot(driver,"Confirm Password input successfully",node);
        Thread.sleep(2000);


        submitUserInfo.get(1).click();
        Thread.sleep(2000);
    }
}
