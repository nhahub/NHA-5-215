import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement find(By locator) {
        return driver.findElement(locator);
    }

    protected List<WebElement> findAll(By locator) {
        return driver.findElements(locator);
    }

    protected int getCount(By locator) {
        return findAll(locator).size();
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            List<WebElement> elements = findAll(locator);
            return !elements.isEmpty() && find(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isElementEnabled(By locator) {
        List<WebElement> elements = findAll(locator);
        return !elements.isEmpty() && find(locator).isEnabled();
    }

    protected void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        highlight(element);
        element.sendKeys(text);
    }

    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        highlight(element);
        element.click();
    }

    protected String getText(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        highlight(element);
        return element.getText();
    }

    protected String getAttribute(By locator, String attribute) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        highlight(element);
        return element.getAttribute(attribute);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void goBack() {
        driver.navigate().back();
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void setViewportSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    protected void highlight(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].style.border='3px solid red'", element);
    }
}