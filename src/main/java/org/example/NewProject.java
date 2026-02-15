package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class NewProject extends BrowserSetup{
    public void create() {
        wait = new WebDriverWait(driver, 120);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("home_addnewproject_button"))).click();
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newproject_marketing_section"))).click();
        } catch (ElementClickInterceptedException e){

            WebElement shadowHost = driver.findElement(By.id("jimo_container"));

            JavascriptExecutor js = (JavascriptExecutor) driver;

            WebElement closeBtn = (WebElement) js.executeScript(
                    "return arguments[0].shadowRoot.querySelector('.poke-block-dismiss-cross')",
                    shadowHost
            );

            closeBtn.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newproject_marketing_section"))).click();

        }
        List<WebElement> useCasesInPopup = driver.findElements(By.xpath("//div[@id=\"test-popup\"]//div[@class=\"bubble-element Text cnvvaR2\"]"));
        for (WebElement useCaseText : useCasesInPopup) {
            System.out.println(useCaseText.getText());
            if (useCaseText.getText().equals("Quick Asset Testing (QAT)")) {
                useCaseText.click();
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException ignored){}
                break;
            }
        }
    }

    public void addImages() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class=\"bubble-element Text cnraEaP\"]")));
        List<WebElement> ImageTypes = driver.findElements(By.xpath("//div[@class=\"bubble-element Text cnraEaP\"]"));
        for(WebElement imageTypeText: ImageTypes){
            System.out.println(imageTypeText.getText());
            if (imageTypeText.getText().equals("Single Image")){
                imageTypeText.click();
            }
        }

        driver.findElement(By.xpath("//button[@class=\"clickable-element bubble-element Button cnraEaD\"]")).click();

        WebElement uploadContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("qat_assets_upload1_section")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", uploadContainer);
        WebElement uploadVersionA = driver.findElement(By.xpath("//div[@class=\"file-input-text\"][1]"));
        uploadVersionA.sendKeys("/Users/kartik/Desktop/pringlesOldLogo.png");


        WebElement uploadVersionB = driver.findElement(By.xpath("//div[@class=\"file-input-text\"][2]"));
        uploadVersionB.sendKeys("/Users/kartik/Desktop/pringlesNewLogo.png");

        WebElement questionSection = driver.findElement(By.id("qat_assets_question_section "));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", questionSection);
        questionSection.clear();
        driver.findElement(By.id("qat_assets_question_section ")).sendKeys("Which of these Logos looks most appealing to you, and why?");

        driver.findElement(By.id("qat_assets_next_button ")).click();

    }
}
