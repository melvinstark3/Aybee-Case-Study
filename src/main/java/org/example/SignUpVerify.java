package org.example;

import com.mailosaur.MailosaurClient;
import com.mailosaur.MailosaurException;
import com.mailosaur.models.Message;
import com.mailosaur.models.MessageSearchParams;
import com.mailosaur.models.SearchCriteria;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.concurrent.TimeUnit.MILLISECONDS;
import static java.util.concurrent.TimeUnit.SECONDS;

public class SignUpVerify extends BrowserSetup{

    final static String emailId = "testUser" + System.currentTimeMillis() + "@" + mailosaurServer;

    public void SignUpPage(){
        wait = new WebDriverWait(driver, 60);
        driver.findElement(By.xpath("//input[@placeholder=\"Company Name\"]")).sendKeys("Test Company");
        driver.findElement(By.xpath("//input[@placeholder=\"First name\"]")).sendKeys("Test First Name");
        driver.findElement(By.xpath("//input[@placeholder=\"Last name\"]")).sendKeys("Test Last Name");
        driver.findElement(By.xpath("//input[@placeholder=\"name@company.com\"]")).sendKeys(emailId);
        driver.findElement(By.xpath("//input[@placeholder=\"Password\"]")).sendKeys("Pass1234");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class=\"clickable-element bubble-element Button cnwaBaR0\"]"))).click();
    }


    public Message waitForEmail(String emailId, MailosaurClient mailosaur) {
        Wait<MailosaurClient> wait = new FluentWait<>(mailosaur)
                .withTimeout(30,SECONDS)
                .pollingEvery(100, MILLISECONDS)
                .ignoring (Exception.class);
        return wait.until(mailosaurClient -> {
            try {
                MessageSearchParams params = new MessageSearchParams();
                params.withServer (mailosaurServerID);
                SearchCriteria criteria = new SearchCriteria();
                System.out.println("Checking Email " + emailId);
                criteria.withSentTo(emailId);
                Message message = mailosaurClient.messages().get(params, criteria);
                return message;
            } catch (MailosaurException | IOException e) {
                return null;
            }
        });
    }


    public String authorizeOTP() {
        MailosaurClient mailosaur = new MailosaurClient(mailosaurAPIKey);
        Message message = waitForEmail(emailId, mailosaur);
        Pattern pattern = Pattern.compile("<strong>.*([0-9]{6}).*</strong>");

        String body;

        if (message.text() != null && message.text().body() != null && !message.text().body().isEmpty()) {
            body = message.text().body();
        } else if (message.html() != null && message.html().body() != null) {
            body = message.html().body();
        } else {
            body = "";
        }

        Matcher matcher = pattern.matcher(body);
        matcher.find();
        String OTP = matcher.group(1);
        System.out.println(OTP);
        return OTP;
    }

    public void activateAccount() {
        wait = new WebDriverWait(driver, 30);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder=\"Security code\"]"))).sendKeys(authorizeOTP());
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class=\"clickable-element bubble-element Button cnwvx4\"]"))).click();
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'bubble-element group-item bubble-r-container flex row')]")));
        } catch (TimeoutException e){
            System.out.println("Error: Something went Wrong: User wasn't registered");
        }
    }
}
