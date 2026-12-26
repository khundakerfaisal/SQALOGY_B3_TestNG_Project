package BasePage;

import UtilityFolder.utilityPages;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

public class Setup {


    public WebDriver driver;
    public ExtentReports extent;
    public ExtentTest test;
    public ExtentTest node;


    @BeforeTest(alwaysRun = true)
    public void openBrowser() {
        extent = utilityPages.getInstance();
        test = extent.createTest("Browser Run successfully");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        test.pass("Browser open successfully");
    }

    @AfterTest(alwaysRun = true)
    public void closeBrowser() {
        driver.quit();
        ExtentTest node=test.createNode("Browser close successfully");
        node.pass("Browser closed");

        extent.flush();
    }
}
