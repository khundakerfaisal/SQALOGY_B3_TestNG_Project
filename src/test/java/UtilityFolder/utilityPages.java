package UtilityFolder;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.io.FileUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class utilityPages {

    public static ExtentReports extent;

    public static ExtentReports getInstance(){
        if (extent ==null){
            ExtentSparkReporter sparkReporter=new ExtentSparkReporter("reports/ExtentReport.html");
            extent=new ExtentReports();
            extent.attachReporter(sparkReporter);
        }
        return extent;
    }

    public static void getScreenShot(WebDriver driver, String message, ExtentTest node) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcFile = ts.getScreenshotAs(OutputType.FILE);
        String screenshotDir = "reports/screenshots/";
        new File(screenshotDir).mkdirs();
        String fileName = "screenshot_" + generateNumber() + ".jpg";
        String fullScreenshotPath = screenshotDir + fileName;
        File destFile=new File(fullScreenshotPath);
        FileUtils.copyFile(srcFile, destFile);
        String relativePath = "screenshots/" + fileName;
        node.pass(message, MediaEntityBuilder.createScreenCaptureFromPath(relativePath).build());
    }
    public static String generateNumber() {
        Random random = new Random();
        return String.valueOf(random.nextInt(9999) + 1111);
    }

    @DataProvider(name = "csvUserInfo")
    public static Object[][] getCsvData() throws IOException {
        String filePath="./src/test/resources/user.csv";
        List<Object> getDataAll=new ArrayList<>();
        CSVParser csvParser=new CSVParser(new FileReader(filePath), CSVFormat.DEFAULT.withFirstRecordAsHeader());
        for (CSVRecord csvRecord:csvParser){
            String username=csvRecord.get("username");
            String password=csvRecord.get("password");
            getDataAll.add(new Object[]{username,password});
        }
        return getDataAll.toArray(new Object[0][]);

    }

    public static void saveEmployeeInfo(String userName,String Password) throws IOException, ParseException {
        String filePath="./src/test/resources/employee.json";
        JSONParser parser=new JSONParser();
        JSONArray lastAddedArray= (JSONArray) parser.parse(new FileReader(filePath));
        JSONObject lastObject=new JSONObject();
        lastObject.put("UserName",userName);
        lastObject.put("Password",Password);

        lastAddedArray.add(lastObject);

        FileWriter writer=new FileWriter(filePath);
        writer.write(lastAddedArray.toJSONString());
        writer.flush();
        writer.close();

    }

    public static JSONObject getEmployee() throws IOException, ParseException {
        String filePath="./src/test/resources/employee.json";
        JSONParser parser=new JSONParser();
        JSONArray lastAddedArray= (JSONArray) parser.parse(new FileReader(filePath));
        JSONObject lastSaveEmp= (JSONObject) lastAddedArray.get(lastAddedArray.size()-1);
        return lastSaveEmp;
    }
}
