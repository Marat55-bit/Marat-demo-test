package ru.course.at.pages;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MyWait {
    private final Logger LOG = LoggerFactory.getLogger(MyWait.class);
    private WebDriverWait wait;
    private int secondsToWait;

    public static MyWait myWait(WebDriver driver, int seconds){
        return new MyWait(driver, seconds);
    }

    public MyWait(WebDriver driver, int seconds){
        this.secondsToWait = seconds;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    public WebElement clickable(WebElement element){
        LOG.info("Ждем " + secondsToWait + " секунд, пока элемент не станет кликабельным: " + element.toString());
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public WebElement visible(WebElement element) {
        LOG.info("Ждем " + secondsToWait + " секунд, пока элемент не появится: " + element.toString());
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public Boolean invisible(WebElement element) {
        LOG.info("Ждем " + secondsToWait + " секунд, пока элемент не исчезнет: " + element.toString());
        return wait.until(ExpectedConditions.invisibilityOf(element));
    }
}