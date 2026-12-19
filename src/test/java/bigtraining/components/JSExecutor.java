package bigtraining.components;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JSExecutor {

    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    public JSExecutor (WebDriver driver, WebDriverWait wait) {
        this.wait = wait;
        this.js = (JavascriptExecutor) driver;
    }


    public void scrollVertical(int y) {
        js.executeScript("window.scrollTo(0," + y + ")");
    }

    public void scrollHorizontal(int x) {
        js.executeScript("window.scrollTo("+ x +",0)");
    }

    public void scrollToCoordinates(int x, int y) {
        js.executeScript("window.scrollTo(" + x + "," + y + ")");
    }


    public void scrollToSpecificElement(String elementXpath) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(elementXpath)));
        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'center'});",
                element
        );
    }

    public void scrollUntilTheBottomOfThePage() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    public void clickOnElement(String cssPath) {
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(cssPath))
        );

        js.executeScript("arguments[0].click();", element);
    }
}