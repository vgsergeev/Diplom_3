package ru.praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;
import ru.praktikum.pages.MainPage;

public class BurgerConstructorTest {

    @Rule
    public DriverFactory factory = new DriverFactory();

    @Test
    @DisplayName("Check go to section Buns in Burger Constructor")
    @Description("Проверка успешного перехода в раздел Булки конструктора бургеров (с первоначальным переключением на раздел Начинки)")
    public void testBunsSectionGoTo() {
        var driver = factory.getDriver();
        var mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.clickOnFillingsSectionButton();
        mainPage.clickOnBunsSectionButton();
        Assert.assertTrue("Не осуществлен переход в раздел Булки",
                mainPage.checkSectionIsDisplayed(mainPage.getBunsSectionPanel()));
    }

    @Test
    @DisplayName("Check go to section Sauces in Burger Constructor")
    @Description("Проверка успешного перехода в раздел Соусы конструктора бургеров (с первоначальным переключением на раздел Начинки)")
    public void testSauceSectionGoTo() {
        var driver = factory.getDriver();
        var mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.clickOnFillingsSectionButton();
        mainPage.clickOnSaucesSectionButton();
        Assert.assertTrue("Не осуществлен переход в раздел Соусы",
                mainPage.checkSectionIsDisplayed(mainPage.getSaucesSectionPanel()));
    }

    @Test
    @DisplayName("Check go to section Fillings in Burger Constructor")
    @Description("Проверка успешного перехода в раздел Начинки конструктора бургеров")
    public void testFillingSectionGoTo() {
        var driver = factory.getDriver();
        var mainPage = new MainPage(driver);
        mainPage.openMainPage();
        mainPage.clickOnFillingsSectionButton();
        Assert.assertTrue("Не осуществлен переход в раздел Начинки",
                mainPage.checkSectionIsDisplayed(mainPage.getFillingsSectionPanel()));
    }
}