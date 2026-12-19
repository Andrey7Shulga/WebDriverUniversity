package bigtraining.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

public class AutocompleteTextfield {

    private final WebDriverWait wait;

    public static final String tabName = "Autocomplete TextField | WebDriverUniversity";
    public static final String inputField_xPath = "//*[@id='myInput']";
    public static final String submitButton_xPath = "//*[@id='submit-button']";
    public static final String itemsList_xPath = "//*[@class='autocomplete-items']/div";
    public static final String letter = "L";
    public static final String itemToChoose = "Linguine";

    public AutocompleteTextfield (WebDriverWait wait) {
        this.wait = wait;
    }

    public record AutocompleteResult(
            List<String> suggestions,
            List<String> highlightedLetters,
            String selectedItem,
            String bodyText
    ) {}

    public AutocompleteResult chooseElementNeeded() {
        List<String> suggestions = new ArrayList<>();
        List<String> highlightedLetters = new ArrayList<>();
        String selectedItem = null;
        String bodyText = null;
        WebElement selectedElement = null;

        List<WebElement> elements = collectWebElementsList(itemsList_xPath);

        for (WebElement element : elements) {
            String highlightedLetter = element.findElement(By.xpath("./strong")).getText();
            highlightedLetters.add(highlightedLetter);

            String value = element.findElement(By.xpath("./input")).getAttribute("value");
            suggestions.add(value);

            if (value.equals(itemToChoose)) {
                selectedItem = value;
                selectedElement = element;
            }
        }

        if (selectedElement != null) {
            wait.until(ExpectedConditions.elementToBeClickable(selectedElement)).click();
            waitUntilElementIsNotVisible(itemsList_xPath);
            clickElement(submitButton_xPath);
            bodyText = getBodyText();
        }

        return new AutocompleteResult(
                suggestions,
                highlightedLetters,
                selectedItem,
                bodyText
        );
    }

    private List<WebElement> collectWebElementsList(String xPath) {
        return wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xPath))
        );
    }

    private void clickElement(String elementXpath) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath(elementXpath))
        );
        element.click();
    }

    private void waitUntilElementIsNotVisible (String xpath) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(xpath)));
    }

    private String getBodyText() {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.tagName("body"))
        );
        return element.getText();
    }
}