package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class addQuestions extends BrowserSetup{
    public void generateQuestion(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newproject_formquestions_addquestion_button"))).click();
        driver.findElement(By.xpath("//textarea[@id='ml-text']")).sendKeys("I would like to understand which among both logos Users prefer more?");
        WebElement languageDropdown = driver.findElement(By.id("newproject_formquestions_addwithAI_language_dropdown"));
        Select language = new Select(languageDropdown);
        language.selectByValue("&quot;english&quot;");
        driver.findElement(By.id("newproject_formquestions_addwithAI_generatequestion_button")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("newproject_formquestions_addwithAI_addquestion_button"))).click();
    }

    public void addManualQuestion(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newproject_formquestions_addquestion_button"))).click();
        driver.findElement(By.xpath("//div[@class=\"clickable-element bubble-element Group coaIraT bubble-r-container flex row\"]")).click();
        driver.findElement(By.id("newproject_formquestions_addquestion_question_element")).sendKeys("What do You Like About the Logo You Selected?");
        WebElement questionTypeDropdown = driver.findElement(By.id("newproject_formquestions_addquestion_typeofquestion_dropdown"));
        Select type = new Select(questionTypeDropdown);
        type.selectByValue("&quot;long_text&quot;");



        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newproject_formquestions_addquestion_button"))).click();
        driver.findElement(By.xpath("//div[@class=\"clickable-element bubble-element Group coaIraT bubble-r-container flex row\"]")).click();
        driver.findElement(By.id("newproject_formquestions_addquestion_question_element")).sendKeys("What Type of Products do You expect this Logo On?");
        type.selectByValue("&quot;multiple_choice&quot;");
        for (int i = 0; i < 2; i++) {
            driver.findElement(By.xpath("(//button[@class=\"clickable-element bubble-element Button coaHxaJ1 flex-aligned-button\"])[3]")).click();
        }
        driver.findElement(By.xpath("(//input[@placeholder=\"Answer option 1\"])[3]")).sendKeys("Chips");
        driver.findElement(By.xpath("(//input[@placeholder=\"Answer option 2\"])[2]")).sendKeys("Biscuits");
        driver.findElement(By.xpath("//input[@placeholder=\"Answer option 3\"]")).sendKeys("Candy");

    }
}
