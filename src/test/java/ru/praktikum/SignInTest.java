package ru.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import net.datafaker.Faker;
import org.junit.*;
import org.openqa.selenium.WebDriver;
import ru.praktikum.pages.*;
import ru.praktikum.utils.*;

import static java.net.HttpURLConnection.HTTP_ACCEPTED;
import static org.hamcrest.CoreMatchers.is;


public class SignInTest {

    private UserPojo user;
    private MainPage mainPage;

    private final Faker faker = new Faker();

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Before
    public void setUpTest() {
        //Get Test Data
        user = new UserPojo();
        user.setName(faker.name().firstName())
                .setEmail(faker.internet().emailAddress())
                .setPassword(faker.internet()
                        .password(6,20,true,true,true));

        //Register new user
        ApiMethods.createUser(user);

        //Base init
        WebDriver driver = factory.getDriver();
        mainPage = new MainPage(driver);
        mainPage.openMainPage();
    }

    @Test
    @DisplayName("Check successful sign in via Sign In Account Button at the Main Page")
    @Description("Проверка успешного входа через кнопку Войти в аккаунт на главной странице")
    public void testSignInClickOnSignInAccountButtonMainPage() {
        LoginPage loginPage = mainPage.clickOnSignInButtonOpenLoginPage();
        loginPage.sendKeysEmail(user.getEmail());
        loginPage.sendKeysPassword(user.getPassword());
        MainPage mainPageGoTo = loginPage.clickOnLoginButtonOpenMainPage();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPageGoTo.checkMainPageIsOpenedByAuthorizedUser());
    }

    @Test
    @DisplayName("Check successful sign in via Personal Account Button at the Main Page")
    @Description("Проверка успешного входа через кнопку Войти в аккаунт на главной странице")
    public void testSignInClickOnPersonalAccountButtonMainPage() {
        LoginPage loginPage = mainPage.clickOnPersonalAccountButtonOpenLoginPage();
        loginPage.sendKeysEmail(user.getEmail());
        loginPage.sendKeysPassword(user.getPassword());
        MainPage mainPageGoTo = loginPage.clickOnLoginButtonOpenMainPage();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPageGoTo.checkMainPageIsOpenedByAuthorizedUser());
    }

    @Test
    @DisplayName("Check successful sign in via Sign In Link at the Register Page")
    @Description("Проверка успешного входа через активную ссылку Войти на странице регистрации")
    public void testSignInClickOnSignInLinkRegisterPage() {
        LoginPage loginPage = mainPage.clickOnSignInButtonOpenLoginPage();
        RegisterPage registerPage = loginPage.clickOnRegisterLinkOpenRegisterPage();
        LoginPage loginPageGoTo = registerPage.clickOnSignInLinkOpenLoginPage();
        loginPageGoTo.sendKeysEmail(user.getEmail());
        loginPageGoTo.sendKeysPassword(user.getPassword());
        MainPage mainPageGoTo = loginPageGoTo.clickOnLoginButtonOpenMainPage();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPageGoTo.checkMainPageIsOpenedByAuthorizedUser());
    }

    @Test
    @DisplayName("Check successful sign in via Sign In Link at the Password Recovery Page")
    @Description("Проверка успешного входа через активную ссылку Войти на странице восстановления пароля")
    public void testSignInClickOnSignInLinkPasswordRecoveryPage() {
        LoginPage loginPage = mainPage.clickOnSignInButtonOpenLoginPage();
        PasswordRecoveryPage passwordRecoveryPage = loginPage.clickOnPasswordRecoveryLink();
        LoginPage loginPageGoTo = passwordRecoveryPage.clickOnSignInLinkOpenLoginPage();
        loginPageGoTo.sendKeysEmail(user.getEmail());
        loginPageGoTo.sendKeysPassword(user.getPassword());
        MainPage mainPageGoTo = loginPageGoTo.clickOnLoginButtonOpenMainPage();
        Assert.assertTrue("Не произошел переход на главную страницу под авторизованным пользователем",
                mainPageGoTo.checkMainPageIsOpenedByAuthorizedUser());
    }

    @After
    public void tearDownTest() {
        String accessToken = ApiMethods
                .loginUser(user)
                .extract().body().path("accessToken");
        if (accessToken != null) {
            user.setAccessToken(accessToken);
            ApiMethods
                    .deleteUser(user)
                    .statusCode(HTTP_ACCEPTED)
                    .body("success", is(true));
        }
    }

}