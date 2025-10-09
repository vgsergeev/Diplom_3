package ru.praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static ru.praktikum.utils.EnvConfig.*;


public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(IMPLICITY_TIMEOUT));
    }

    private final By mainPageLocator = By.xpath(".//h1[text()='Соберите бургер']");
    private final By mainPageAuthorizedUserLocator = By.xpath(".//button[text()='Оформить заказ']");

    //Locators for Authorization buttons
    private final By personalAccountHeaderButton = By.cssSelector(".AppHeader_header__link__3D_hX[href='/account']");
    private final By signInAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");

    //Locators for Constructor buttons
    private final By bunsSectionButton = By.xpath(".//div[contains(@class, 'tab_tab__1SPyG') and .//span[text()='Булки']]");
    private final By saucesSectionButton = By.xpath(".//div[contains(@class, 'tab_tab__1SPyG') and .//span[text()='Соусы']]");
    private final By fillingsSectionButton = By.xpath(".//div[contains(@class, 'tab_tab__1SPyG') and .//span[text()='Начинки']]");

    //Locators for Constructor panels
    private final By bunsSectionPanelLocator = By.xpath(".//h2[text()='Булки']");
    private final By saucesSectionPanelLocator = By.xpath(".//h2[text()='Соусы']");
    private final By fillingsSectionPanelLocator = By.xpath(".//h2[text()='Начинки']");


    @Step("Open Main Page")
    public void openMainPage() {
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.presenceOfElementLocated(mainPageLocator));
    }

    @Step("Check Main Page is opened by Authorized User")
    public boolean checkMainPageIsOpenedByAuthorizedUser () {
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(mainPageAuthorizedUserLocator)));
        return driver.findElement(mainPageAuthorizedUserLocator).isDisplayed();
    }

    @Step("Open Login Page via Personal Account Button")
    public LoginPage clickOnPersonalAccountButtonOpenLoginPage() {
        driver.findElement(personalAccountHeaderButton).click();
        return new LoginPage(driver);
    }

    @Step("Open Login Page via Sign In Button")
    public LoginPage clickOnSignInButtonOpenLoginPage() {
        driver.findElement(signInAccountButton).click();
        return new LoginPage(driver);
    }

    @Step("Click on Section Buns Button in Burger Constructor")
    public void clickOnBunsSectionButton() {
        driver.findElement(bunsSectionButton).click();
    }

    @Step("Click on Section Sauces Button in Burger Constructor")
    public void clickOnSaucesSectionButton() {
        driver.findElement(saucesSectionButton).click();
    }

    @Step("Click on Section Fillings Button in Burger Constructor")
    public void clickOnFillingsSectionButton() {
        driver.findElement(fillingsSectionButton).click();
    }

    @Step("Get panel of the Buns Section in Burger Constructor")
    public WebElement getBunsSectionPanel() {
        return driver.findElement(bunsSectionPanelLocator);
    }

    @Step("Get panel of the Sauces Section in Burger Constructor")
    public WebElement getSaucesSectionPanel() {
        return driver.findElement(saucesSectionPanelLocator);
    }

    @Step("Get panel of the Fillings Section in Burger Constructor")
    public WebElement getFillingsSectionPanel() {
        return driver.findElement(fillingsSectionPanelLocator);
    }

    @Step("Check that section in Burger Constructor is visible")
    public boolean checkSectionIsDisplayed (WebElement sectionPanel) {
        wait.until(ExpectedConditions.visibilityOf(sectionPanel));
        return sectionPanel.isDisplayed();
    }

}