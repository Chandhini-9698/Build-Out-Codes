package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import java.beans.Transient;
import java.io.IOException;
import java.sql.Wrapper;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    @Test
    public void testCase01()throws InterruptedException {
        Wrappers wrappers = new Wrappers(driver);
        wrappers.navigateToGoogleForms();
        wrappers.fillFirstTextBox("Crio Learner");
        wrappers.fillReasonForPracAutomation("I want to be the best QA Engineer! ");
        wrappers.yOEInAutomation();
        String[] learnedInCrioList = {"Java","Selenium","TestNG"};
        wrappers.learnedInCrio(learnedInCrioList);
        wrappers.addressedAs("Mrs");
        Thread.sleep(3000);
        wrappers.fillDateTimeAndSubmit(7);
        //happy Coding
    }

    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }
   
    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}