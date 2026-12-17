package ru.yandex.praktikum.scooter.pageobject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

import java.util.Objects;

public class MainPage extends BasePage {
    private By topOrderButton = By.xpath(".//div[@class = 'Header_Nav__AGCXC']/button[text() = 'Заказать']");
    private By bottomOrderButton = By.className("Button_UltraBig__UU3Lp");
    private By orderStatusButton = By.xpath(".//button[text() = 'Статус заказа']");

    private By orderNumberInput = By.xpath(".//input[@placeholder = 'Введите номер заказа']");
    private By orderStatusGoButton = By.xpath(".//button[text() = 'Go!']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public By getAccordionLocator(int index) {
        return By.id(String.format("accordion__heading-%d", index));
    }

    public By getDropDownItem(int index) {
        return By.id(String.format("accordion__panel-%d", index));
    }

    public void clickAccordionItem(int index) {
        getDriver().findElement(getAccordionLocator(index)).click();
    }

    public void clickOrderButton(String button) {

        if (Objects.equals(button, "top")) {
            waitingElementToBeClickable(3, topOrderButton);
            getDriver().findElement(topOrderButton).click();
        }
        if (Objects.equals(button, "bottom")) {
            waitingElementToBeClickable(3, bottomOrderButton);
            ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView();", getDriver().findElement(bottomOrderButton));
            getDriver().findElement(bottomOrderButton).click();
        }
    }

    public void clickOrderStatusButton() {
        getDriver().findElement(orderStatusButton).click();
    }

    public void setIncorrectOrderNumber() {
        waitingElementToBeClickable(3, orderNumberInput);
        getDriver().findElement(orderNumberInput).clear();
        getDriver().findElement(orderNumberInput).sendKeys("000");
    }

    public void clickOrderStatusGoButton() {
        getDriver().findElement(orderStatusGoButton).click();
    }
}
