package ru.yandex.praktikum.scooter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Objects;

public class DriverSetUp {
    private WebDriver driver;

    public DriverSetUp(String driverName) {
        if (Objects.equals(driverName, "Chrome")) {
            ChromeOptions options = new ChromeOptions();
            driver = new ChromeDriver(options);
            driver.get("https://qa-scooter.education-services.ru/");
        } else if (Objects.equals(driverName, "Mozilla")) {
            FirefoxOptions options = new FirefoxOptions();
            driver = new FirefoxDriver(options);
            driver.get("https://qa-scooter.education-services.ru/");
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}
