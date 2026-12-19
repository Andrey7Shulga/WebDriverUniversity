package bigtraining.components;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Utility class for browser scrolling and JavaScript-based element interaction.
public class JSExecutor {

    // Shared explicit wait instance and JavaScript executor for the current WebDriver.
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    public JSExecutor(WebDriver driver, WebDriverWait wait) {
        this.wait = wait;
        this.js = (JavascriptExecutor) driver;
    }

    // Scroll the page vertically to the specified Y coordinate.
    public void scrollVertical(int y) {
        js.executeScript("window.scrollTo(0," + y + ")");
    }

    // Scroll the page horizontally to the specified X coordinate.
    public void scrollHorizontal(int x) {
        js.executeScript("window.scrollTo(" + x + ",0)");
    }

    // Scroll the page to the specified X and Y coordinates.
    public void scrollToCoordinates(int x, int y) {
        js.executeScript("window.scrollTo(" + x + "," + y + ")");
    }

    // Wait for the element to appear in the DOM and scroll it into the center of the viewport.
    public void scrollToSpecificElement(String elementXpath) {
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(elementXpath))
        );
        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'center'});",
                element
        );
    }

    // Scroll to the bottom of the page.
    public void scrollUntilTheBottomOfThePage() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    // Wait for the element to appear in the DOM and click it using JavaScript.
    public void clickOnElement(String cssPath) {
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(cssPath))
        );

        js.executeScript("arguments[0].click();", element);
    }
}