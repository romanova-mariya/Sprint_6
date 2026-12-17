package ru.yandex.praktikum.scooter.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.scooter.DriverSetUp;
import ru.yandex.praktikum.scooter.pageobject.MainPage;

import java.util.stream.Stream;

public class LogoTest {
    private WebDriver driver;

    @ParameterizedTest
    @MethodSource("driverData")
    public void checkScooterLogo(String driverName) {
        DriverSetUp objDriverSetUp = new DriverSetUp(driverName);
        driver = objDriverSetUp.getDriver();

        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickOrderButton("top");

        objMainPage.waitingUrlMatches(5, "https://qa-scooter.education-services.ru/order");
        objMainPage.clickScooterLogo();
        objMainPage.waitingUrlMatches(5, "https://qa-scooter.education-services.ru/");
    }

    @ParameterizedTest
    @MethodSource("driverData")
    public void checkYandexLogo(String driverName) {
        DriverSetUp objDriverSetUp = new DriverSetUp(driverName);
        driver = objDriverSetUp.getDriver();

        String originalWindow = driver.getWindowHandle();

        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickYandexLogo();
        objMainPage.waitingNumberOfWindows(5, 2);

        String newWindow = driver.getWindowHandles().stream()
                .filter(window -> !window.equals(originalWindow))
                .findFirst()
                .get();

        driver.switchTo().window(newWindow);
        objMainPage.waitingUrlMatches(5, "https://ya.ru/");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    static Stream<String> driverData() {
        return Stream.of("Chrome", "Mozilla");
    }
}
