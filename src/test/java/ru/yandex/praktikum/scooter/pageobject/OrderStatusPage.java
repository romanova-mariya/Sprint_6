package ru.yandex.praktikum.scooter.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderStatusPage extends BasePage {
    private By notFoundImgLocator = By.className("Track_NotFound__6oaoY");

    public OrderStatusPage(WebDriver driver) {
        super(driver);
    }

    public void checkNotFoundImg() {
        waitingVisibilityOfElementLocated(5, notFoundImgLocator);
    }
}
