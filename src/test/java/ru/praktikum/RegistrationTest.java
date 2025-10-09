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


public class RegistrationTest {

    private UserPojo user;
    private RegisterPage registerPage;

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

        //Main Page and Login Page steps
        WebDriver driver = factory.getDriver();
        MainPage mainPage = new MainPage(driver);
        mainPage.openMainPage();
        LoginPage loginPage = mainPage.clickOnSignInButtonOpenLoginPage();
        registerPage = loginPage.clickOnRegisterLinkOpenRegisterPage();
    }

    @Test
    @DisplayName("Check successful new unique user registration")
    @Description("Проверка успешной регистрации нового уникального пользователя")
    public void testNewUniqueUserRegister() {
        registerPage.sendKeysName(user.getName());
        registerPage.sendKeysEmail(user.getEmail());
        registerPage.sendKeysPassword(user.getPassword());
        LoginPage loginPageGoTo = registerPage.clickOnRegisterButton();
        Assert.assertTrue("Не произошел переход на страницу авторизации",
                loginPageGoTo.checkLoginPageIsOpened());
    }

    @Test
    @DisplayName("Check invalid password registration error")
    @Description("Проверка сообщения об ошибке при вводе невалидного пароля (менее 6 символов) в форме регистрации")
    public void testInvalidPasswordErrorCheck() {
        registerPage.sendKeysName(user.getName());
        registerPage.sendKeysEmail(user.getEmail());
        registerPage.sendKeysPassword(faker.internet()
                .password(1,5,true,true,true));
        registerPage.clickOnRegisterButton();
        Assert.assertTrue("Сообщение о некорректном пароле не появилось",
                registerPage.checkInvalidPasswordMessageIsVisible());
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