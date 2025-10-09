package ru.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static ru.praktikum.utils.EnvConfig.*;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(IMPLICITY_TIMEOUT));
    }

    private final By nameField = By.xpath(".//fieldset[1]/div/div/input");
    private final By emailField = By.xpath(".//fieldset[2]/div/div/input");
    private final By passwordField = By.xpath(".//input[@name = 'Пароль']");
    private final By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    private final By signInLink = By.cssSelector(".Auth_link__1fOlj[href='/login']");
    private final By invalidPasswordMessage = By.xpath(".//p[contains(@class, 'input__error') and text()='Некорректный пароль']");


    @Step("Entering name in Name Field")
    public void sendKeysName(String name) {
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(nameField)));
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Entering email in Email Field")
    public void sendKeysEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(emailField)));
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Entering password in Password Field")
    public void sendKeysPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(passwordField)));
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Click on Register Button")
    public LoginPage clickOnRegisterButton() {
        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView();", driver.findElement(registerButton));
        driver.findElement(registerButton).click();
        return new LoginPage(driver);
    }

    @Step("Click on Sign In Link at the page bottom and open Login Page")
    public LoginPage clickOnSignInLinkOpenLoginPage() {
        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView();", driver.findElement(signInLink));
        driver.findElement(signInLink).click();
        return new LoginPage(driver);
    }

    @Step("Check invalid password error message")
    public boolean checkInvalidPasswordMessageIsVisible () {
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(invalidPasswordMessage)));
        return driver.findElement(invalidPasswordMessage).isDisplayed();
    }

}