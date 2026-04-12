package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    ChromeDriver driver;
    /*
     * Write your selenium wrappers here
     */
    String url = "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform";
    public Wrappers(ChromeDriver driver){
        this.driver=driver;

    }
    public WebElement webDriverWaitElement(By locator){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));

    }
    
    public void navigateToGoogleForms(){
        if(! driver.getCurrentUrl().equals(this.url)){
            driver.get(this.url);
            System.out.println("navigated to currentUrl: "+ this.driver.getCurrentUrl());
            return;
        }

    }
    public void fillFirstTextBox(String Name){
        WebElement FirstTextField =driver.findElement(By.xpath("//input[@type='text']"));
        webDriverWaitElement(By.xpath("//input[@type='text']"));
        FirstTextField.click();
        FirstTextField.sendKeys(Name);
        
    }
    public void fillReasonForPracAutomation(String reasonForPracAuto) {
        long epochTime=System.currentTimeMillis() /1000;
       String timeStr=String.valueOf(epochTime);
        System.out.println("epochTime:" +epochTime);
        WebElement reasonForPracAutoText= driver.findElement(By.xpath("//div[@class='Pc9Gce Wic03c']//child::textarea"));
        webDriverWaitElement(By.xpath("//div[@class='Pc9Gce Wic03c']//child::textarea"));
        reasonForPracAutoText.sendKeys(reasonForPracAuto + timeStr);

    }
    public void yOEInAutomation(){
        WebElement yOERadioValue =driver.findElement(By.xpath("//div[@data-value='0 - 2']"));
        yOERadioValue.click();
    }
    public void learnedInCrio(String[] learnedInCrioList){
            
        for (int i=0; i < learnedInCrioList.length;i++){
            String value = learnedInCrioList[i];
            WebElement learnedInCrioCheckBox= driver.findElement(By.xpath("//div[contains(@aria-label,'" + value + "')]"));
            learnedInCrioCheckBox.click();
    }
    }
    public void addressedAs(String addressed){
        WebElement addressDropdown = webDriverWaitElement(By.xpath("//div[@jsname='d9BH4c']/descendant::span[1]"));
        addressDropdown.click();
        WebElement addressValueElement = webDriverWaitElement(By.xpath("//div[contains(@class,'OA0qNb')]//ancestor::span[contains(text(),'"+ addressed +"')]"));
        //WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(2));
        addressValueElement.click();
       
    }
    public void fillDateTimeAndSubmit(int minusValue) {
        LocalDate date = LocalDate.now().minusDays(minusValue);
        String formattedDate = date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        System.out.println("formattedDate:"+ formattedDate);
        driver.findElement(By.xpath("//input[@type='date']")).sendKeys(formattedDate);
        WebElement timefieldHr = webDriverWaitElement(By.xpath("//div[@class='Xb9hP']//input[@max='23']"));
        LocalTime time = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH");
        String formattedTime = time.format(formatter);
        DateTimeFormatter formatterMin = DateTimeFormatter.ofPattern("mm");
        String formattedTimeMin = time.format(formatterMin);
        WebElement timefieldMin = webDriverWaitElement(By.xpath("//div[@class='Xb9hP']//input[@max='59']"));
        timefieldHr.click();
        timefieldHr.sendKeys(formattedTime);
        timefieldMin.click();
        timefieldMin.sendKeys(formattedTimeMin);
        driver.findElement(By.xpath("//span[contains(text(),'Submit')]")).click();
        WebElement successMsg = driver.findElement(By.xpath("//div[contains(text(),'Thanks for your response, Automation Wizard!')]"));
        String successMsgTxt = successMsg.getText();
        System.out.println("Success Message Text :" + successMsgTxt);
}
}
