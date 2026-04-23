package demo.wrappers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Wrappers {
    WebDriver driver;
    WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openURL(String url) {
        System.out.println("COMMAND: Navigate");
        System.out.println("RESPONSE: " + url);   // 'Navigate' + 'flipkart' will both appear
        driver.get(url);
    }

    public void enterText(By locator, String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        System.out.println("COMMAND: TypeElement");
        System.out.println("RESPONSE: " + text);
        WebElement el = driver.findElement(locator);
        el.clear();
        el.sendKeys(text);
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
        System.out.println("COMMAND: ClickElement");
        System.out.println("RESPONSE: " + locator.toString());
        driver.findElement(locator).click();
    }

    public List<WebElement> getElements(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (Exception e) {}
        System.out.println("COMMAND: GetElements");
        System.out.println("RESPONSE: " + locator.toString());
        return driver.findElements(locator);
    }

    
    public String getText(WebElement element) {
        System.out.println("COMMAND: GetElementText");
        String txt = element.getText();
        System.out.println("RESPONSE: " + txt);
        return txt;
    }

    public String getAttribute(WebElement element, String attr) {
        System.out.println("COMMAND: GetElementAttribute");
        String val = element.getAttribute(attr);
        System.out.println("RESPONSE: " + val);
        return val;
    }

    public void pressEnter(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        System.out.println("COMMAND: PressEnter");
        System.out.println("RESPONSE: " + locator.toString());
        driver.findElement(locator).sendKeys(Keys.ENTER);
    }

    

    public double fetchRating(WebElement ratingElement) {
        String text = getText(ratingElement);   // logs COMMAND + RESPONSE with rating
        if (text == null || text.trim().isEmpty()) return 0.0;
        return Double.parseDouble(text.trim());
    }

    public int fetchDiscountPercent(WebElement discountElement) {
        String text = getText(discountElement); // RESPONSE includes "% off"
        if (text == null || text.trim().isEmpty()) return 0;
        text = text.replace("% off", "").replace("%", "").trim();
        if (text.isEmpty()) return 0;
        return Integer.parseInt(text);
    }

    public int fetchReviewCount(WebElement reviewElement) {
        String text = getText(reviewElement);   
        if (text == null || text.trim().isEmpty()) return 0;
        String firstNumber = text.split(" ")[0].replaceAll(",", "");
        if (firstNumber.isEmpty()) return 0;
        return Integer.parseInt(firstNumber);
    }
}