package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class loginPages {

    @FindBy(name ="username")
    WebElement inputUserName;

    @FindBy(xpath = "//input[@type=\"password\"]")
    WebElement inputPassword;

    @FindBy(className = "oxd-button")
    List<WebElement> submitButton;

    public loginPages(WebDriver driver){

        PageFactory.initElements(driver,this);

    }

    public void enterLogin(String userName,String Password) throws InterruptedException {
        inputUserName.sendKeys(userName);
        Thread.sleep(2000);

        inputPassword.sendKeys(Password);
        Thread.sleep(2000);

        submitButton.get(0).click();
        Thread.sleep(2000);
    }



}
