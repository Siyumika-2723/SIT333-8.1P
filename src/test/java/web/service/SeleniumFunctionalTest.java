package web.service;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class SeleniumFunctionalTest {

    WebDriver driver;
    WebDriverWait wait;
    String baseUrl = "http://127.0.0.1:8081";

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    public void login(String username, String password) {
        driver.get(baseUrl + "/login");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("username")));
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("passwd")).sendKeys(password);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    public void answerQ1() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        driver.findElement(By.name("number1")).sendKeys("3");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("7");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    public void answerQ2() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        driver.findElement(By.name("number1")).sendKeys("9");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("5");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    @Test
    public void testLoginSuccess() {
        login("ahsan", "ahsan_pass");
        wait.until(ExpectedConditions.urlContains("/q1"));
        assert driver.getCurrentUrl().contains("/q1");
    }

    @Test
    public void testLoginFailure() {
        login("wrong", "wrong");
        wait.until(ExpectedConditions.urlContains("/login"));
        assert driver.getPageSource().contains("Incorrect credentials.");
    }

    @Test
    public void testQ1CorrectAnswer() {
        login("ahsan", "ahsan_pass");
        answerQ1();
        wait.until(ExpectedConditions.urlContains("/q2"));
        assert driver.getCurrentUrl().contains("/q2");
    }

    @Test
    public void testQ1WrongAnswer() {
        login("ahsan", "ahsan_pass");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        driver.findElement(By.name("number1")).sendKeys("3");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("99");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        assert driver.getPageSource().contains("Wrong answer, try again.");
    }

    @Test
    public void testQ1EmptySubmit() {
        login("ahsan", "ahsan_pass");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[type='submit']")));
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        assert driver.getPageSource().contains("Please fill in all fields.");
    }

    @Test
    public void testQ2CorrectAnswer() {
        login("ahsan", "ahsan_pass");
        answerQ1();
        answerQ2();
        wait.until(ExpectedConditions.urlContains("/q3"));
        assert driver.getCurrentUrl().contains("/q3");
    }

    @Test
    public void testQ2WrongAnswer() {
        login("ahsan", "ahsan_pass");
        answerQ1();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        driver.findElement(By.name("number1")).sendKeys("9");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("99");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        assert driver.getPageSource().contains("Wrong answer, try again.");
    }

    @Test
    public void testQ3CorrectAnswer() {
        login("ahsan", "ahsan_pass");
        answerQ1();
        answerQ2();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        driver.findElement(By.name("number1")).sendKeys("3");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("12");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        wait.until(ExpectedConditions.urlToBe(baseUrl + "/"));
        assert driver.getCurrentUrl().equals(baseUrl + "/");
    }

    @Test
    public void testQ3WrongAnswer() {
        login("ahsan", "ahsan_pass");
        answerQ1();
        answerQ2();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        driver.findElement(By.name("number1")).sendKeys("3");
        driver.findElement(By.name("number2")).sendKeys("4");
        driver.findElement(By.name("result")).sendKeys("99");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.name("number1")));
        assert driver.getPageSource().contains("Wrong answer, try again.");
    }
}