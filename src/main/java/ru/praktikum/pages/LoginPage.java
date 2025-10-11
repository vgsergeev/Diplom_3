package ru.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static ru.praktikum.utils.EnvConfig.IMPLICITY_TIMEOUT;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(IMPLICITY_TIMEOUT));
    }

    //Locators for Login Form elements
    private final By emailField = By.xpath(".//input[@name = 'name']");
    private final By passwordField = By.xpath(".//input[@name = 'Пароль']");
    private final By loginButton = By.xpath(".//button[text()='Войти']");

    //Locators for active links
    private final By registerLink = By.cssSelector(".Auth_link__1fOlj[href='/register']");
    private final By passwordRecoveryLink = By.cssSelector(".Auth_link__1fOlj[href='/forgot-password']");


    @Step("Check Login Page is opened")
    public boolean checkLoginPageIsOpened () {
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(loginButton)));
        return driver.findElement(loginButton).isDisplayed();
    }

    @Step("Click on Register Link at the page bottom and open Register Page")
    public RegisterPage clickOnRegisterLinkOpenRegisterPage() {
        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView();", driver.findElement(registerLink));
        driver.findElement(registerLink).click();
        return new RegisterPage(driver);
    }

    @Step("Click on Password Recovery Link at the page bottom")
    public PasswordRecoveryPage clickOnPasswordRecoveryLink() {
        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView();", driver.findElement(passwordRecoveryLink));
        driver.findElement(passwordRecoveryLink).click();
        return new PasswordRecoveryPage(driver);
    }

    @Step("Entering email in Email Field")
    public void sendKeysEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Entering password in Password Field")
    public void sendKeysPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Click on Login Button")
    public MainPage clickOnLoginButtonOpenMainPage() {
        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView();", driver.findElement(loginButton));
        driver.findElement(loginButton).click();
        return new MainPage(driver);
    }

}