package ru.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import net.datafaker.Faker;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.praktikum.pages.*;


public class RegistrationTest {

    private final Faker faker = new Faker();
    private LoginPage loginPage;
    private RegisterPage registerPage;

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Before
    public void setUpTest() {
        WebDriver driver = factory.getDriver();
        var mainPage = new MainPage(driver);
        //Main Page and Login Page steps
        mainPage.openMainPage();
        loginPage = mainPage.clickOnSignInButtonOpenLoginPage();
        registerPage = loginPage.clickOnRegisterLinkOpenRegisterPage();
    }

    @Test
    @DisplayName("Check successful new unique user registration")
    @Description("Проверка успешной регистрации нового уникального пользователя")
    public void testNewUniqueUserRegister() {
        registerPage.sendKeysName(faker.name().firstName());
        registerPage.sendKeysEmail(faker.internet().emailAddress());
        registerPage.sendKeysPassword(faker.internet()
                .password(6,20,true,true,true));
        registerPage.clickOnRegisterButton();
        Assert.assertTrue("Не произошел переход на страницу авторизации",
                loginPage.checkLoginPageIsOpened());
    }

    @Test
    @DisplayName("Check invalid password registration error")
    @Description("Проверка сообщения об ошибке при вводе невалидного пароля (менее 6 символов) в форме регистрации")
    public void testInvalidPasswordErrorCheck() {
        registerPage.sendKeysName(faker.name().firstName());
        registerPage.sendKeysEmail(faker.internet().emailAddress());
        registerPage.sendKeysPassword(faker.internet()
                .password(1,5,true,true,true));
        registerPage.clickOnRegisterButton();
        Assert.assertTrue("Сообщение о некорректном пароле не появилось",
                registerPage.checkInvalidPasswordMessageIsVisible());
    }

}