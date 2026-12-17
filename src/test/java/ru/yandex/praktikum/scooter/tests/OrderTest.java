package ru.yandex.praktikum.scooter.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import ru.yandex.praktikum.scooter.DriverSetUp;
import ru.yandex.praktikum.scooter.pageobject.MainPage;
import ru.yandex.praktikum.scooter.pageobject.OrderPage;
import ru.yandex.praktikum.scooter.pageobject.OrderStatusPage;


import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {
    private WebDriver driver;

    @ParameterizedTest
    @MethodSource("orderInputParameters")
    public void checkOrderPositiveFlow(String driverName, String button, String name, String surname, String address, int metroIndex,
                                       String phoneNum, int day, String period, String colour, String comment) {
        DriverSetUp objDriverSetUp = new DriverSetUp(driverName);
        driver = objDriverSetUp.getDriver();

        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickOrderButton(button);

        OrderPage objOrderPage = new OrderPage(driver);
        objOrderPage.setOrderInputName(name);
        objOrderPage.setOrderInputSurname(surname);
        objOrderPage.setOrderInputAddress(address);
        objOrderPage.selectOrderMetro(metroIndex);
        objOrderPage.setOrderInputPhoneNum(phoneNum);
        objOrderPage.clickButtonNext();

        objOrderPage.pickDate(day);
        objOrderPage.setPeriodSelect(period);
        objOrderPage.setColourSelect(colour);
        objOrderPage.setCommentInput(comment);
        objOrderPage.clickButtonOrder();

        objOrderPage.clickModalButtonYes();
        objOrderPage.checkModalOrderCreatedVisibility();
    }

    @ParameterizedTest
    @MethodSource("inputErrorParameters")
    public void checkOrderInputErrors(String driverName, String button, String name, String surname, String address, String phoneNum) {
        DriverSetUp objDriverSetUp = new DriverSetUp(driverName);
        driver = objDriverSetUp.getDriver();

        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickOrderButton("top");
        objMainPage.clickOrderButton(button);

        OrderPage objOrderPage = new OrderPage(driver);
        objOrderPage.setOrderInputName(name);
        objOrderPage.setOrderInputSurname(surname);
        objOrderPage.setOrderInputAddress(address);
        objOrderPage.setOrderInputPhoneNum(phoneNum);
        objOrderPage.clickButtonNext();

        assertTrue(objOrderPage.checkNameErrorLabel());
        assertTrue(objOrderPage.checkSurnameErrorLabel());
        assertTrue(objOrderPage.checkAddressErrorLabel());
        assertTrue(objOrderPage.checkMetroErrorLabel());
        assertTrue(objOrderPage.checkPhoneNumErrorLabel());
    }

    @ParameterizedTest
    @MethodSource("driverData")
    public void checkIncorrectOrderStatus(String driverName) {
        DriverSetUp objDriverSetUp = new DriverSetUp(driverName);
        driver = objDriverSetUp.getDriver();

        MainPage objMainPage = new MainPage(driver);
        objMainPage.clickOrderStatusButton();
        objMainPage.setIncorrectOrderNumber();
        objMainPage.clickOrderStatusGoButton();

        OrderStatusPage objOrderStatusPage = new OrderStatusPage(driver);
        objOrderStatusPage.checkNotFoundImg();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    static Stream<Arguments> orderInputParameters() {
        return Stream.of(
                Arguments.of("Chrome", "top", "Мария", "Романова", "Самара", 5, "12345678900", 29, "двое суток", "black", "жду самокат"),
                Arguments.of("Chrome", "top", "Алена", "Егорова", "Тольятти", 2, "98765432100", 25, "четверо суток", "grey", "хочу скорее самокат"),
                Arguments.of("Chrome", "bottom", "Мария", "Романова", "Самара", 5, "12345678900", 29, "двое суток", "black", "жду самокат"),
                Arguments.of("Chrome", "bottom", "Алена", "Егорова", "Тольятти", 2, "98765432100", 25, "четверо суток", "grey", "хочу скорее самокат"),
                Arguments.of("Mozilla", "top", "Мария", "Романова", "Самара", 5, "12345678900", 29, "двое суток", "black", "жду самокат"),
                Arguments.of("Mozilla", "top", "Алена", "Егорова", "Тольятти", 2, "98765432100", 25, "четверо суток", "grey", "хочу скорее самокат"),
                Arguments.of("Mozilla", "bottom", "Мария", "Романова", "Самара", 5, "12345678900", 29, "двое суток", "black", "жду самокат"),
                Arguments.of("Mozilla", "bottom", "Алена", "Егорова", "Тольятти", 2, "98765432100", 25, "четверо суток", "grey", "хочу скорее самокат")
        );
    }

    static Stream<Arguments> inputErrorParameters() {
        return Stream.of(
                Arguments.of("Chrome", "top", "123", "123", "123", "000"),
                Arguments.of("Mozilla", "top", "123", "123", "123", "000")
        );
    }

    static Stream<String> driverData() {
        return Stream.of("Chrome", "Mozilla");
    }
}
