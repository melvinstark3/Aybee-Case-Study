package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.Set;

public class previewForm extends BrowserSetup{


    public void handleOptions(String xpath, String optionToSelect){
        List<WebElement> formOptions = driver.findElements(By.xpath(xpath));
        for(WebElement optionText: formOptions){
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

    public previewForm(){
        driver.findElement(By.id("newproject_formquestions_previewjourney_button")).click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> windowHandles = driver.getWindowHandles();
        String mainWindowHandle = driver.getWindowHandle();
        String newTabHandle = "";
        for (String handle : windowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                newTabHandle = handle;
                break;
            }
        }
        driver.switchTo().window(newTabHandle);


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class=\"bubble-element Text cnqaNd0 bubble-r-vertical-center\"]")));
        handleOptions("//div[@class=\"bubble-element Text cnqaNd0 bubble-r-vertical-center\"]","Male");
        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cmrml0\"]")).click();
        handleOptions("//div[@class=\"bubble-element Text cnqaNd0 bubble-r-vertical-center\"]","18 to 24");
        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cmrml0\"]")).click();
        handleOptions("//div[@class=\"bubble-element Text cmruaR2 bubble-r-vertical-center\"]","I agree");
        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cnaRaMl1\"]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class=\"bubble-element Group cnjoj bubble-r-container flex column\"]")));
        List<WebElement> questionOptions = driver.findElements(By.xpath("//div[@class=\"bubble-element Text cnqaNd0 bubble-r-vertical-center\"]"));
        for(WebElement optionText: questionOptions){
            System.out.println(optionText.getText());
            if (optionText.equals("Choose: B")){
                optionText.click();
            }
        }

        driver.findElement(By.id("input1")).sendKeys("Lorem Ipsum Dolor Sit Amet. Lorem Ipsum Dolor Sit Amet. Lorem");
        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cnjvaH\"]")).click();


        handleOptions("//div[@class=\"bubble-element Text cnqaNq0 bubble-r-vertical-center\"]","Logo A");
        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cnaMaLx\"]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("textInputDesk"))).sendKeys("Lorem ipsum dolor sit amet, consectetur.");
        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cnaMaLx\"]")).click();

        handleOptions("//div[@class=\"bubble-element Text cnqaNj0 bubble-r-vertical-center\"]","Chips");
        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cnaMaLx\"]")).click();


    }
}
