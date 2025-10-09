package ru.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class PasswordRecoveryPage {

    private final WebDriver driver;

    public PasswordRecoveryPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By signInLink = By.cssSelector(".Auth_link__1fOlj[href='/login']");

    @Step("Click on Sign In Link at the page bottom and open Login Page")
    public LoginPage clickOnSignInLinkOpenLoginPage() {
        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView();", driver.findElement(signInLink));
        driver.findElement(signInLink).click();
        return new LoginPage(driver);
    }

}