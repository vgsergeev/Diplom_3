package ru.praktikum;

import lombok.Getter;
import org.junit.rules.ExternalResource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import static ru.praktikum.utils.EnvConfig.*;

@Getter
public class DriverFactory extends ExternalResource {

    private WebDriver driver;

    public void initDriver() {
        if("yandex".equals(System.getProperty("browser"))) {
            startYandex();
        } else {
            startChrome();
        }
    }

    private void startChrome() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICITY_TIMEOUT));
        driver.manage().window().maximize();
    }

    private void startYandex() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\Doorstranger\\yandex\\Diplom\\Diplom_3\\src\\test\\resources\\yandexdriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Users\\Doorstranger\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(EXPLICITY_TIMEOUT));
        driver.manage().window().maximize();
    }

    @Override
    protected void before() {
        initDriver();
    }

    @Override
    protected void after() {
        driver.quit();
    }
}