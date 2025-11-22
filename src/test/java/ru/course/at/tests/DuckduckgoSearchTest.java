package ru.course.at.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import ru.course.at.pages.MainPage;
import ru.course.at.pages.ResultsPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class DuckduckgoSearchTest {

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
    public void searchResultsTests() {
        String input = "Selenium";
        MainPage mp = new MainPage(driver);
        mp.sendText(input);
        WebElement searchPageField = driver.findElement(By.cssSelector("input#search_form_input"));
        assertEquals(input, searchPageField.getAttribute("value"));
    }

    @Test
    public void firstSearchResultsTests() {
        String input = "Selenium";
        MainPage mp = new MainPage(driver);
        mp.sendText(input);
        ResultsPage rp = new ResultsPage(driver);
        rp.clickElement(0);
        String expectedUrl = "https://www.selenium.dev/";
        String currentUrl = driver.getCurrentUrl();
        assertEquals(expectedUrl, currentUrl);
    }
}
