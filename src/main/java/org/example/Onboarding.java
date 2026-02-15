package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class Onboarding extends BrowserSetup{

    public void handleBubbleOptions(String optionToSelect){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'bubble-element group-item bubble-r-container flex row')]/div/div[2]/div")));
        List<WebElement> bubbleOptions = driver.findElements(By.xpath("//div[contains(@class,'bubble-element group-item bubble-r-container flex row')]/div/div[2]/div"));
        for(WebElement optionText: bubbleOptions){
            System.out.println(optionText.getText());
            if (optionText.getText().equals(optionToSelect)){
                optionText.click();
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException ignored){}
                break;
            }
        }
    }

    public void question1(){
        System.out.println("Options Displayed for Question 1 are as Follows: ");
        handleBubbleOptions("Product Testing");
    }


    public void question2(){
        wait = new WebDriverWait(driver, 60);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class=\"bubble-element Text cnwnb4 clickable-element\"]")));
        System.out.println("Options Displayed for Question 2 are as Follows: ");
        //handleBubbleOptions("Product Owner");
        driver.findElement(By.xpath("//input[@placeholder='Enter your option']")).sendKeys("Test User");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"bubble-element Text cnwnb4 clickable-element\"]"))).click();
    }

    public void question3(){
        System.out.println("Options Displayed for Question 3 are as Follows: ");
        handleBubbleOptions("No, I’m new to this");
    }

    public void question4(){
        driver.findElement(By.xpath("//textarea[@placeholder=\"e.g. LinkedIn, Aybee Team\"]")).sendKeys("Aybee Team");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class=\"bubble-element Text cnwnb4 clickable-element\"]"))).click();
    }
}
