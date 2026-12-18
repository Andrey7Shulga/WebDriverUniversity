package bigtraining.pages;

import bigtraining.components.Helper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

public class DropD_CheckB_RadioB {

    private final Helper helper;

    public DropD_CheckB_RadioB(WebDriver driver, WebDriverWait wait) {
        this.helper = new Helper(driver, wait);
    }

    public static final String tabName = "WebDriver | Dropdown Menu(s) | Checkboxe(s) | Radio Button(s)";
    public static final String ddmFirstXpath = "//select[@id='dropdowm-menu-1']";
    public static final String ddmSecondXpath = "//select[@id='dropdowm-menu-2']";
    public static final String ddmThirdXpath = "//select[@id='dropdowm-menu-3']";
    public static final String ddmAreaXpath = "//h2[contains(text(), 'Dropdown Menu(s)')]/following-sibling::div";
    public static final String checkBoxesCommonXpath = "//label";
    public static final String checkBoxesEndXpath = "//input";
    //Radio buttons
    public static final String radioButtonsCommonXpath = "//*[@id='radio-buttons']/descendant::*[@type='radio']";
    //*[@type='radio'][ancestor::*[@id='radio-buttons']]
    //Radio buttons disabled
    public static final String rbDisablebCommonXpath = "//form[@id='radio-buttons-selected-disabled']//input";
    //DropDown disabled
    public static final String ddDisablebCommonXpath = "//select[@id='fruit-selects']";

    public void selectNeededElements(List<WebElement> abc, String opt1, String opt2) {
        for (int i = 0; i < abc.size(); i++) {
            String text = abc.get(i).getText();

            if (opt1.equals(text) || opt2.equals(text)) {
                WebElement checkBox = helper.collectClickableWebElement(
                        checkBoxesCommonXpath + "[" + (i + 1) + "]" + checkBoxesEndXpath
                );

                if (!checkBox.isSelected()) {
                    checkBox.click();
                }
            }
        }
    }

    public List<List<Boolean>> activateRadioButtons(List<WebElement> abc) {
        List<List<Boolean>> selectedStates = new ArrayList<>();

        for (int i = 0; i < abc.size(); i++) {
            WebElement radioButton = helper.collectClickableWebElement(
                    radioButtonsCommonXpath + "[" + (i + 1) + "]"
            );

            if (!radioButton.isSelected()) {
                radioButton.click();
            }

            List<Boolean> currentState = abc.stream()
                    .map(WebElement::isSelected)
                    .toList();

            selectedStates.add(currentState);
        }

        return selectedStates;
    }
}