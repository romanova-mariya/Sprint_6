package ru.yandex.praktikum.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage extends BasePage {
    private By orderInputName = By.xpath(".//input[@placeholder = '* Имя']");
    private By orderInputSurname = By.xpath(".//input[@placeholder = '* Фамилия']");
    private By orderInputAddress = By.xpath(".//input[@placeholder = '* Адрес: куда привезти заказ']");
    private By orderMetroSelect = By.className("select-search__input");
    private By orderInputPhoneNum = By.xpath(".//input[@placeholder = '* Телефон: на него позвонит курьер']");
    private By buttonNext = By.xpath(".//button[text() = 'Далее']");

    private By datePicker = By.xpath(".//input[@placeholder = '* Когда привезти самокат']");
    private By periodSelect = By.className("Dropdown-control");
    private By commentInput = By.xpath(".//input[@placeholder = 'Комментарий для курьера']");
    private By buttonOrder = By.xpath(".//div[@class = 'Order_Buttons__1xGrp']/button[text() = 'Заказать']");

    private By orderModalButtonYes = By.xpath(".//button[text() = 'Да']");

    private By modalOrderCreated = By.xpath(".//div[@class = 'Order_Modal__YZ-d3']//button[text() = 'Посмотреть статус']");

    private By nameErrorLabel = By.xpath(".//div[text() = 'Введите корректное имя']");
    private By surnameErrorLabel = By.xpath(".//div[text() = 'Введите корректную фамилию']");
    private By addressErrorLabel = By.xpath(".//div[text() = 'Введите корректный адрес']");
    private By metroErrorLabel = By.xpath(".//div[text() = 'Выберите станцию']");
    private By phoneNumErrorLabel = By.xpath(".//div[text() = 'Введите корректный номер']");

    public OrderPage(WebDriver driver) {
        super(driver);
    }

    public By getMetroValueLocator(int index) {
        return By.xpath(String.format(".//button[@value = '%d']", index));
    }

    public By getDateLocator(int day) {
        return By.xpath(String.format("//div[contains(@class, 'react-datepicker__day') and text()='%d']", day));
    }

    public By getPeriodDropdownLocator(String period) {
        return By.xpath(String.format(".//div[@class = 'Dropdown-menu']/div[text() = '%s']", period));
    }

    public By getColourSelect(String colour) {
        return By.id(String.format("%s", colour));
    }

    public void setOrderInputName(String name) {
        waitingElementToBeClickable(3, orderInputName);
        getDriver().findElement(orderInputName).clear();
        getDriver().findElement(orderInputName).sendKeys(name);
    }

    public void setOrderInputSurname(String surname) {
        getDriver().findElement(orderInputSurname).clear();
        getDriver().findElement(orderInputSurname).sendKeys(surname);
    }

    public void setOrderInputAddress(String address) {
        getDriver().findElement(orderInputAddress).clear();
        getDriver().findElement(orderInputAddress).sendKeys(address);
    }

    public void selectOrderMetro(int index) {
        getDriver().findElement(orderMetroSelect).click();
        getDriver().findElement(getMetroValueLocator(index)).click();
    }

    public void setOrderInputPhoneNum(String phoneNum) {
        getDriver().findElement(orderInputPhoneNum).clear();
        getDriver().findElement(orderInputPhoneNum).sendKeys(phoneNum);
    }

    public void clickButtonNext() {
        getDriver().findElement(buttonNext).click();
    }

    public void pickDate(int day) {
        waitingElementToBeClickable(3, datePicker);
        getDriver().findElement(datePicker).click();
        getDriver().findElement(getDateLocator(day)).click();
        new WebDriverWait(getDriver(), Duration.ofSeconds(5))
                .until(ExpectedConditions.invisibilityOfElementLocated(
                        By.className("react-datepicker__month-container")));
    }

    public void setPeriodSelect(String period) {
        getDriver().findElement(periodSelect).click();
        getDriver().findElement(getPeriodDropdownLocator(period)).click();
    }

    public void setColourSelect(String colour) {
        getDriver().findElement(getColourSelect(colour)).click();
    }

    public void setCommentInput(String comment) {
        getDriver().findElement(commentInput).clear();
        getDriver().findElement(commentInput).sendKeys(comment);
    }

    public void clickButtonOrder() {
        getDriver().findElement(buttonOrder).click();
    }

    public void clickModalButtonYes() {
        waitingElementToBeClickable(3, orderModalButtonYes);
        getDriver().findElement(orderModalButtonYes).click();
    }

    public void checkModalOrderCreatedVisibility() {
        waitingVisibilityOfElementLocated(5, modalOrderCreated);
    }

    public boolean checkNameErrorLabel() {
        return getDriver().findElement(nameErrorLabel).isDisplayed();
    }

    public boolean checkSurnameErrorLabel() {
        return getDriver().findElement(surnameErrorLabel).isDisplayed();
    }

    public boolean checkAddressErrorLabel() {
        return getDriver().findElement(addressErrorLabel).isDisplayed();
    }

    public boolean checkMetroErrorLabel() {
        return getDriver().findElement(metroErrorLabel).isDisplayed();
    }

    public boolean checkPhoneNumErrorLabel() {
        return getDriver().findElement(phoneNumErrorLabel).isDisplayed();
    }
}
