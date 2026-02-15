package org.example;

public class Main extends BrowserSetup {
    public static void main(String[] args){
        invokeBrowser();
        driver.navigate().to("https://platform.aybee.ai/");
        new SignUpVerify().SignUpPage();
        new SignUpVerify().activateAccount();
        new Onboarding().question1();
        new Onboarding().question2();
        new Onboarding().question3();
        new Onboarding().question4();
        new NewProject().create();
        new NewProject().addImages();
        new addQuestions().generateQuestion();
        new addQuestions().addManualQuestion();
        new previewForm();

    }
}