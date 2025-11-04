package ru.course.at;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class SeleniumDemoTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://duckduckgo.com/");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void search() {
        String input = "Selenium";
        WebElement searchField = driver.findElement(By.cssSelector("#searchbox_input"));
        searchField.sendKeys(input);
        searchField.submit();
        WebElement searchPageField = driver.findElement(By.cssSelector("input#search_form_input"));
        assertEquals(input, searchPageField.getAttribute("value"));
    }

    @Test
    public void testFirstSearchResult() {
        String input = "Selenium";
        WebElement searchField = driver.findElement(By.cssSelector("#searchbox_input"));
        searchField.sendKeys(input);
        searchField.submit();
        List<WebElement> result = driver.findElements(By.cssSelector("h2 > a > span"));
        clickOnLink(result, 0);
        String expectedUrl = "https://www.selenium.dev/";
        String currentUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, currentUrl, "Cсылка должна вести на selenium.dev!");
    }

    private void clickOnLink(List<WebElement> links, int index) {
        links.get(index).click();
        System.out.println("Кликаем по ссылке №" + index);
    }
}
