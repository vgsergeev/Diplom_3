package ru.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.praktikum.pages.MainPage;

public class BurgerConstructorTest {

    private MainPage mainPage;

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Before
    public void setUpTest() {
        //Base init
        WebDriver driver = factory.getDriver();
        mainPage = new MainPage(driver);
        mainPage.openMainPage();
    }

    @Test
    @DisplayName("Check go to section Buns in Burger Constructor")
    @Description("Проверка успешного перехода в раздел Булки конструктора бургеров (с первоначальным переключением на раздел Начинки)")
    public void testBunsSectionGoTo() {
        mainPage.clickOnFillingsSectionButton();
        mainPage.clickOnBunsSectionButton();
        mainPage.WaitScrollUntilSectionIsVisibleToUser(mainPage.getBunsSectionPanel());
        Assert.assertTrue("Не осуществлен переход в раздел Булки",
                mainPage.checkSectionButtonIsActive(mainPage.getBunsSectionButton()));
    }

    @Test
    @DisplayName("Check go to section Sauces in Burger Constructor")
    @Description("Проверка успешного перехода в раздел Соусы конструктора бургеров (с первоначальным переключением на раздел Начинки)")
    public void testSauceSectionGoTo() {
        mainPage.clickOnSaucesSectionButton();
        mainPage.WaitScrollUntilSectionIsVisibleToUser(mainPage.getSaucesSectionPanel());
        Assert.assertTrue("Не осуществлен переход в раздел Соусы",
                mainPage.checkSectionButtonIsActive(mainPage.getSaucesSectionButton()));
    }

    @Test
    @DisplayName("Check go to section Fillings in Burger Constructor")
    @Description("Проверка успешного перехода в раздел Начинки конструктора бургеров")
    public void testFillingSectionGoTo() {
        mainPage.clickOnFillingsSectionButton();
        mainPage.WaitScrollUntilSectionIsVisibleToUser(mainPage.getFillingsSectionPanel());
        Assert.assertTrue("Не осуществлен переход в раздел Начинки",
                mainPage.checkSectionButtonIsActive(mainPage.getFillingsSectionButton()));
    }
}