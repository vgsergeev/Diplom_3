package ru.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import net.datafaker.Faker;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import ru.praktikum.pages.*;

public class SignInTest {

    private final Faker faker = new Faker();
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;

    private String email;
    private String password;

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Before
    public void setUpTest() {
        //Create new user
        var driver = factory.getDriver();
        mainPage = new MainPage(driver);
        //Main Page and Login Page steps
        mainPage.openMainPage();
        loginPage = mainPage.clickOnSignInButtonOpenLoginPage();
        registerPage = loginPage.clickOnRegisterLinkOpenRegisterPage();
        //Registration steps
        email = faker.internet().emailAddress();
        password = faker.internet()
                .password(6,20,true,true,true);
        registerPage.sendKeysName(faker.name().firstName());
        registerPage.sendKeysEmail(email);
        registerPage.sendKeysPassword(password);
        registerPage.clickOnRegisterButton();
    }

    @Test
    @DisplayName("Check successful sign in via Sign In Account Button at the Main Page")
    @Description("Проверка успешного входа через кнопку Войти в аккаунт на главной странице")
    public void testSignInClickOnSignInAccountButtonMainPage() {
        mainPage.openMainPage();
        mainPage.clickOnSignInButtonOpenLoginPage();
        loginPage.sendKeysEmail(email);
        loginPage.sendKeysPassword(password);
        loginPage.clickOnLoginButton();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPage.checkMainPageIsOpenedByAuthorizedUser());
    }

    @Test
    @DisplayName("Check successful sign in via Personal Account Button at the Main Page")
    @Description("Проверка успешного входа через кнопку Войти в аккаунт на главной странице")
    public void testSignInClickOnPersonalAccountButtonMainPage() {
        mainPage.openMainPage();
        mainPage.clickOnPersonalAccountButtonOpenLoginPage();
        loginPage.sendKeysEmail(email);
        loginPage.sendKeysPassword(password);
        loginPage.clickOnLoginButton();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPage.checkMainPageIsOpenedByAuthorizedUser());
    }

    @Test
    @DisplayName("Check successful sign in via Sign In Link at the Register Page")
    @Description("Проверка успешного входа через активную ссылку Войти на странице регистрации")
    public void testSignInClickOnSignInLinkRegisterPage() {
        mainPage.openMainPage();
        mainPage.clickOnSignInButtonOpenLoginPage();
        loginPage.clickOnRegisterLinkOpenRegisterPage();
        registerPage.clickOnSignInLinkOpenLoginPage();
        loginPage.sendKeysEmail(email);
        loginPage.sendKeysPassword(password);
        loginPage.clickOnLoginButton();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPage.checkMainPageIsOpenedByAuthorizedUser());
    }

    @Test
    @DisplayName("Check successful sign in via Sign In Link at the Password Recovery Page")
    @Description("Проверка успешного входа через активную ссылку Войти на странице восстановления пароля")
    public void testSignInClickOnSignInLinkPasswordRecoveryPage() {
        mainPage.openMainPage();
        mainPage.clickOnSignInButtonOpenLoginPage();
        PasswordRecoveryPage passwordRecoveryPage = loginPage.clickOnPasswordRecoveryLink();
        passwordRecoveryPage.clickOnSignInLinkOpenLoginPage();
        loginPage.sendKeysEmail(email);
        loginPage.sendKeysPassword(password);
        loginPage.clickOnLoginButton();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPage.checkMainPageIsOpenedByAuthorizedUser());
    }

}