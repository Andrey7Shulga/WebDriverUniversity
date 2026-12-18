package bigtraining.components;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Helper {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    public Helper(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        actions = new Actions(driver);
    }

    public Helper(WebDriverWait wait) {
        this.wait = wait;
    }

    public Helper() {}

    public List<WebElement> collectWebElementsList (String xPath) {
        Objects.requireNonNull(xPath);
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xPath)));
    }

    public WebElement collectVisibleWebElement (String xPath) {
        Objects.requireNonNull(xPath);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xPath)));
    }

    public WebElement collectClickableWebElement (String xPath) {
        Objects.requireNonNull(xPath);
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xPath)));
    }

    public Alert collectAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    public void openPageNeeded(String menuClickXpath, String switchToTabXpath) {
        //click to element on Menu Page
        clickElement(menuClickXpath);
        //switch to the next tab
        switchToTab(switchToTabXpath);
    }

    public void switchToTab(String tabName){
        List<String> tab = new ArrayList<>(driver.getWindowHandles());
        List<String> tabList = new ArrayList<>();

        for (String tabElement : tab) {
            tabList.add(driver.switchTo().window(tabElement).getTitle());
            driver.switchTo().window(tab.get(0));
            if (tabList.get(tab.indexOf(tabElement)).equals(tabName)) {
                driver.switchTo().window(tabElement);
                return;
            }
        }
    }

    public void scrollBarElementActivate(String elementXpath) {
        collectClickableWebElement(elementXpath).sendKeys(Keys.END);
    }

    public void sendKeysToElement(String elementXpath, String text) {
        collectClickableWebElement(elementXpath).sendKeys(text);
    }

    public List<String> clickEnabledElementsAndCollectValues(List<WebElement> elements) {
        List<String> values = new ArrayList<>();

        for (WebElement element : elements) {
            if (element.isEnabled()) {
                element.click();
                values.add(element.getAttribute("value"));
            }
        }

        return values;
    }

    public List<Boolean> deselectAllElementsFromList(
            List<WebElement> elements,
            String startXpath,
            String endXpath
    ) {
        List<Boolean> selectedStates = new ArrayList<>();

        for (int i = 0; i < elements.size(); i++) {
            WebElement checkbox = collectClickableWebElement(
                    startXpath + "[" + (i + 1) + "]" + endXpath
            );

            if (checkbox.isSelected()) {
                checkbox.click();
                wait.until(ExpectedConditions.elementSelectionStateToBe(checkbox, false));
            }

            selectedStates.add(checkbox.isSelected());
        }

        return selectedStates;
    }

    public void selectDropDownElement (String selectXpath, String value) {
        Select sel = new Select(collectClickableWebElement(selectXpath));
        sel.selectByValue(value);
    }

    public String getTextFromElement (String elementXpath) {
        return collectVisibleWebElement(elementXpath).getText();
    }

    public boolean bodyGetTextToCompare(String text) {
        return driver.findElement(By.tagName("body")).getText().contains(text);
    }

    public void clickElement(String elementXpath) {
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath(elementXpath)
                )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Disable smooth scrolling to make positioning deterministic.
        js.executeScript(
                "document.documentElement.style.scrollBehavior = 'auto';"
        );

        // Scroll the element to the center of the viewport.
        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'center'});",
                element
        );

        // Wait until the element is clickable.
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(elementXpath)
                )
        );

        element.click();
    }

    public void clickElementFromList (String elementsListXpath, String elementText) {
        List<WebElement> daysList = collectWebElementsList(elementsListXpath);
        for (WebElement myDay : daysList) {
            if (myDay.getText().equals(elementText)) {
                myDay.click();
                break;
            }
        }
    }

    /**
     * ACTIONS BLOCK - START
     */
    public void actionMoveAndClickElement(String xPath) {
        actions.moveToElement(collectClickableWebElement(xPath), 50, 20)
                .click()
                .build()
                .perform();
    }

    public void dragAndDropTest(String dragXpath, String dropXpath) {
        actions.dragAndDrop(collectClickableWebElement(dragXpath), collectClickableWebElement(dropXpath))
                .pause(2000)
                .build()
                .perform();
    }

    public void doubleClickTest (String xPath) {
        actions.doubleClick(collectClickableWebElement(xPath))
                .pause(2000)
                .build()
                .perform();
    }

    public void clickAndHoldTest (String xPath) {
        actions.clickAndHold(collectClickableWebElement(xPath))
                .pause(2000)
                .build()
                .perform();
    }

    public void hoverAnElementNeeded (String xPath) {
        actions.moveToElement(collectClickableWebElement(xPath))
                .build()
                .perform();
    }

    public void typeAndSubmitNewElement (String elementXPath, String newValue) {
        actions.click(collectClickableWebElement(elementXPath))
                .sendKeys(newValue)
                .sendKeys(Keys.ENTER)
                .build().perform();
    }

    /**
     * ACTIONS BLOCK - END
     */

    public String getTextFromAttribute (String xpath, String attribute) {
        return collectClickableWebElement(xpath).getAttribute(attribute);
    }

    public void waitAttributeToHaveValue (String xpath, String attribute, String value) {
        wait.until(ExpectedConditions.attributeContains(By.xpath(xpath), attribute, value));
    }


    public void setValue (String xpath, String val) {
        WebElement element = collectClickableWebElement(xpath);
        element.clear();
        element.sendKeys(val);
    }

    public void waitUntilElementsValueIsAbsence (String xPath, String elementValue) {
        wait.until(ExpectedConditions.not(
                ExpectedConditions.textToBePresentInElementLocated(By.xpath(xPath), elementValue)));
    }

    public void waitUntilElementIsPresented (String elementXpath, String elementText) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath(elementXpath), elementText));
    }

    public void sleep (int timeout) {
        try {
            Thread.sleep(timeout);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void waitUntilElementIsNotVisible (String xpath) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xpath)));
    }

    /**
     * ALERTS
     */
    public void alertAccept() {
        collectAlert().accept();
    }

    public String getTextFromAlert() {
        return collectAlert().getText();
    }

    public void alertDismiss() {
        collectAlert().dismiss();
    }
    /*** END ALERTS ***/
}