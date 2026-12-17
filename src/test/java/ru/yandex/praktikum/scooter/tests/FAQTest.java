package ru.yandex.praktikum.scooter.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.praktikum.scooter.DriverSetUp;
import ru.yandex.praktikum.scooter.pageobject.MainPage;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class FAQTest {
    private WebDriver driver;

    @ParameterizedTest
    @MethodSource("questionsAndAnswers")
    public void checkFAQAnswer(String driverName, int index, String expectedAnswer) {
        DriverSetUp objDriverSetUp = new DriverSetUp(driverName);
        driver = objDriverSetUp.getDriver();

        MainPage objMainPage = new MainPage(driver);

        objMainPage.scrollToBottom();

        objMainPage.clickAccordionItem(index);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.textToBePresentInElementLocated(
                        objMainPage.getDropDownItem(index), expectedAnswer
                ));
        String actualAnswer = driver.findElement(objMainPage.getDropDownItem(index)).getText();
        assertEquals(expectedAnswer, actualAnswer);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    static Stream<Arguments> questionsAndAnswers() {
        return Stream.of(
                Arguments.of("Chrome", 0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of("Chrome", 1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."),
                Arguments.of("Chrome", 2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."),
                Arguments.of("Chrome", 3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."),
                Arguments.of("Chrome", 4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."),
                Arguments.of("Chrome", 5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."),
                Arguments.of("Chrome", 6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."),
                Arguments.of("Chrome", 7, "Да, обязательно. Всем самокатов! И Москве, и Московской области."),
                Arguments.of("Mozilla", 0, "Сутки — 400 рублей. Оплата курьеру — наличными или картой."),
                Arguments.of("Mozilla", 1, "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."),
                Arguments.of("Mozilla", 2, "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."),
                Arguments.of("Mozilla", 3, "Только начиная с завтрашнего дня. Но скоро станем расторопнее."),
                Arguments.of("Mozilla", 4, "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."),
                Arguments.of("Mozilla", 5, "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."),
                Arguments.of("Mozilla", 6, "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."),
                Arguments.of("Mozilla", 7, "Да, обязательно. Всем самокатов! И Москве, и Московской области.")
        );
    }
}
