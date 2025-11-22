package ru.course.at.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ResultsPage {

    @FindBy(css = "#searchbox_input")
    private WebElement searchField;

    @FindBy(css = "h2 > a > span")
    private List<WebElement> results;


    public void clickElement(int index) {
        results.get(index).click();
        System.out.println("Кликаем по ссылке №" + index);

    }

    public ResultsPage(WebDriver driver) {
        PageFactory.initElements(driver, this);


    }
}
