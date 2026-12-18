package bigtraining.tests;

import bigtraining.components.Menu;
import bigtraining.listeners.JUnitTestExtension;
import bigtraining.pages.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebElement;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(JUnitTestExtension.class)
public class Testing extends BaseTest {

    @Test
    public void testContactUsPage () {
        //click to get the 'Contact Us' Page
        hp.openPageNeeded(Menu.contact_usXpath, ContactUs.tabName);
        //type the data to the fields
        cu.typeData();
        //compare input data and actual data
        assertAll(
                () -> assertEquals("Chris", cu.getAttribute(ContactUs.fnameXpath, "value")),
                () -> assertEquals("Boil", cu.getAttribute(ContactUs.lnameXpath, "value")),
                () -> assertEquals("1@hotmail.com", cu.getAttribute(ContactUs.emailXpath, "value")),
                () -> assertEquals("Hello, World", cu.getAttribute(ContactUs.commentsXpath, "value"))
        );
        hp.clickElement(ContactUs.resetButtonXpath);
        //validate all the fields to
        assertAll(
                () -> assertEquals("", cu.getAttribute(ContactUs.fnameXpath, "value")),
                () -> assertEquals("", cu.getAttribute(ContactUs.lnameXpath, "value")),
                () -> assertEquals("", cu.getAttribute(ContactUs.emailXpath, "value")),
                () -> assertEquals("", cu.getAttribute(ContactUs.commentsXpath, "value"))
        );
        //re-input data to submit
        cu.typeData();
        hp.clickElement(ContactUs.submitButtonXpath);
        //get the element message
        assertThat(hp.getTextFromElement(ContactUs.validMessageXpath)).isEqualTo(ContactUs.validMessage);
    }

    @ParameterizedTest
    @MethodSource("dataprovider.ContactUsDataProvider#submitToUs")
    public void testContactUsDataProvider(
            String fNameValue,
            String lNameValue,
            String emailValue,
            String commentsValue,
            String message,
            String messageTwo
    ) {
        //click to get the 'Contact Us' Page
        hp.openPageNeeded(Menu.contact_usXpath, ContactUs.tabName);
        //type data to be verified
        cu.typeDataProvider(fNameValue, lNameValue, emailValue, commentsValue);
        //click on submit button
        hp.clickElement(ContactUs.submitButtonXpath);
        //messages assertion
        assertTrue(hp.bodyGetTextToCompare(message));
        if (!messageTwo.isBlank()) {
            assertTrue(hp.bodyGetTextToCompare(messageTwo));
        }
    }

     @Test
     public void buttonsClickTest () {
         //click to get the 'BUTTON CLICKS' Page
         hp.openPageNeeded(Menu.button_clicks_usXpath, ButtonClick.tabName);
         //getting MoveAndClick action asserting a success window message and close the popup window
         hp.actionMoveAndClickElement(ButtonClick.ActionMoveClickButton_Xpath);
         assertThat(hp.getTextFromElement(ButtonClick.passTextXpath)).isEqualTo(ButtonClick.passText);

         hp.clickElement(ButtonClick.CloseButton);
         //click the WebElement button asserting a success window message and close the popup window
         hp.clickElement(ButtonClick.webElementClickButton_Xpath);
         assertThat(hp.getTextFromElement(ButtonClick.webPassTextXpath)).isEqualTo(ButtonClick.webPassText);

         hp.clickElement(ButtonClick.webCloseButton);
         //javascript click asserting a success window message and close the popup window
         jsExecutor.clickOnElement("#button2");
         assertThat(hp.getTextFromElement(ButtonClick.jsPassTextXpath)).isEqualTo(ButtonClick.jsPassText);

         hp.clickElement(ButtonClick.jsCloseButton);
     }

    @Test
    public void toDoList() {
        //click to get the 'TO DO LIST' Page
        hp.openPageNeeded(Menu.toDoList_click_Xpath, ToDoList.tabName);
        //create and check a list of elements names
        List<String> containerNames = tdl.checkContainerSizeAndGetNamesList();
        assertThat(containerNames.size()).isEqualTo(3);

        String elementToDeleteXpath =
                tdl.findNeededElementXpath(containerNames, ToDoList.nameToDelete);

        hp.hoverAnElementNeeded(elementToDeleteXpath);

        //delete an element
        hp.clickElement(elementToDeleteXpath + "/span/i");
        hp.waitUntilElementsValueIsAbsence(ToDoList.elementXpathToFindText, ToDoList.nameToDelete);
        //check a list of elements names
        containerNames = tdl.checkContainerSizeAndGetNamesList();
        assertThat(containerNames.size()).isEqualTo(2);

        //submit a new element
        hp.typeAndSubmitNewElement(ToDoList.newElementFieldXpath, ToDoList.newName);
        hp.waitUntilElementIsPresented(ToDoList.elementXpathToFindText, ToDoList.newName);
        //check a list of elements names
        containerNames = tdl.checkContainerSizeAndGetNamesList();
        assertThat(containerNames.size()).isEqualTo(3);
    }

    @Test
    public void dropdownBlock () {
        //click to get the 'Dropdown Menu(s) | Checkboxe(s) | Radio Button(s)' Page
        hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName);

        //select the dropDown elements needed and check their presenting
        hp.selectDropDownElement(DropD_CheckB_RadioB.ddmFirstXpath, "sql");
        hp.selectDropDownElement(DropD_CheckB_RadioB.ddmSecondXpath, "junit");
        hp.selectDropDownElement(DropD_CheckB_RadioB.ddmThirdXpath, "css");
        hp.waitUntilElementIsPresented(DropD_CheckB_RadioB.ddmAreaXpath, "SQL");
        hp.waitUntilElementIsPresented(DropD_CheckB_RadioB.ddmAreaXpath, "JUnit");
        hp.waitUntilElementIsPresented(DropD_CheckB_RadioB.ddmAreaXpath, "CSS");
    }

    @Test
    public void checkboxBlock () {
        //click to get the 'Dropdown Menu(s) | Checkboxe(s) | Radio Button(s)' Page
        hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName);

        //get checkBoxes list
        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.checkBoxesCommonXpath);
        assertThat(abc).hasSize(4);

        //check whether any checkbox is selected and deselect it if it is
        List<Boolean> selectedStates = hp.deselectAllElementsFromList(
                abc,
                DropD_CheckB_RadioB.checkBoxesCommonXpath,
                DropD_CheckB_RadioB.checkBoxesEndXpath);

        assertThat(selectedStates).containsOnly(false);

        //select elements with names 'Option 2' and 'Option 4'
        dcr.selectNeededElements(abc, "Option 2", "Option 4");

        List<WebElement> checkBoxes = hp.collectWebElementsList(
                DropD_CheckB_RadioB.checkBoxesCommonXpath + "//input"
        );

        List<Boolean> selectedStatesAfterSelection = checkBoxes.stream()
                .map(WebElement::isSelected)
                .toList();

        assertThat(selectedStatesAfterSelection)
                .containsExactly(false, true, false, true);
    }

    @Test
    public void radioButtonsBlock () {
        //click to get the 'Dropdown Menu(s) | Checkboxe(s) | Radio Button(s)' Page
        hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName);

        //get radioButtons list
        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.radioButtonsCommonXpath);
        assertThat(abc).hasSize(5);

        //select radioButtons alternately checking if only one is selected at the same time
        List<List<Boolean>> selectedStates = dcr.activateRadioButtons(abc);

        assertThat(selectedStates).hasSize(abc.size());

        for (int i = 0; i < selectedStates.size(); i++) {
            assertThat(selectedStates.get(i))
                    .hasSize(abc.size())
                    .containsOnlyOnce(true);

            assertThat(selectedStates.get(i).get(i)).isTrue();
        }
    }

    @Test
    public void radioButtonsDisabledBlock () {
        //click to get the 'Dropdown Menu(s) | Checkboxe(s) | Radio Button(s)' Page
         hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName);

        //get radioButtons list
        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.rbDisablebCommonXpath);
        assertThat(abc).hasSize(3);

        //select radioButtons alternately checking if only one is disabled
        List<String> values = hp.clickEnabledElementsAndCollectValues(abc);

        assertThat(values)
                .hasSize(2)
                .doesNotContain("cabbage");
    }

    @Test
    public void dropDownWithDisabledElement () {
        //click to get the 'Dropdown Menu(s) | Checkboxe(s) | Radio Button(s)' Page
        hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName);

        //get dropDown options list
        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.ddDisablebCommonXpath + "/option");
        assertThat(abc).hasSize(4);

        List<String> values = hp.clickEnabledElementsAndCollectValues(abc);
        assertThat(values)
                .hasSize(3)
                .doesNotContain("orange");
    }

    @Test
    public void actions () {
        hp.openPageNeeded(Menu.actions_Xpath, ActionsTest.tabName);

        //drop and down and check the result
        hp.dragAndDropTest(ActionsTest.dropFromXpath, ActionsTest.dropToXpath);
        hp.waitUntilElementIsPresented(ActionsTest.dropToXpath, "Dropped!");

        //double-click on an element
        hp.doubleClickTest(ActionsTest.doubleClickXpath);
        hp.waitAttributeToHaveValue(ActionsTest.doubleClickXpath, "class", "div-double-click double");

        //hover on the left element
        hp.hoverAnElementNeeded(ActionsTest.hoverLeftXpath);
        hp.clickElement(ActionsTest.leftLinkXpath);

        assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
        hp.alertAccept();

        //hover on the center element
        hp.hoverAnElementNeeded(ActionsTest.hoverCenterXpath);
        hp.clickElement(ActionsTest.centerLinkXpath);

        assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
        hp.alertAccept();

        //hover on the right element to click the first link
        hp.hoverAnElementNeeded(ActionsTest.hoverRightXpath);
        //get links list
        List<WebElement> abc = hp.collectWebElementsList(
                ActionsTest.rightLinksListXpath);
        assertThat(abc).hasSize(2);
        abc.getFirst().click();

        assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
        hp.alertAccept();

        //hover on the right element to click the second link
        hp.hoverAnElementNeeded(ActionsTest.hoverRightXpath);
        //get links list
        abc.get(1).click();

        assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
        hp.alertAccept();

        //click and hold action
        hp.clickAndHoldTest(ActionsTest.clickAndHoldXpath);
        String text = hp.getTextFromElement(ActionsTest.clickAndHoldXpath);
        assertThat(text).contains("Well done!");
    }

    @Test
    public void closePopupsAndAlerts () {
        hp.openPageNeeded(Menu.popUpAlerts_Xpath, PopUpAlerts.tabName);

        hp.clickElement(PopUpAlerts.javaScriptAlertButton);
        hp.alertAccept();

        hp.clickElement(PopUpAlerts.modalPopupButton);
        hp.clickElement(PopUpAlerts.modalAlertClose);

        hp.clickElement(PopUpAlerts.javaScriptConfBoxButton);
        hp.alertDismiss();
        String message = hp.getTextFromElement(PopUpAlerts.javaScriptConfBoxMessage);
        assertThat(message).isEqualTo("You pressed Cancel!");

        hp.clickElement(PopUpAlerts.ajaxLoaderButton);
        hp.clickElement(PopUpAlerts.ajaxAnswerButton);
        hp.clickElement(PopUpAlerts.modalAlertClose);
    }

    @Test
    public void appearDisappearText() {
        hp.openPageNeeded(Menu.appearDisappearText_Xpath, AccordionTextAffects.tabName);
        ata.clickAndWait(
                AccordionTextAffects.manualTesting_Xpath,
                AccordionTextAffects.manualTesting_Text);
        ata.clickAndWait(
                AccordionTextAffects.cucumberBDD_Xpath,
                AccordionTextAffects.cucumberBDD_Text);
        ata.clickAndWait(
                AccordionTextAffects.automationTesting_Xpath,
                AccordionTextAffects.automationTesting_Text);

        //wait for proper loading
        hp.waitUntilElementIsPresented(AccordionTextAffects.hiddenTextArea_Xpath, AccordionTextAffects.textForWaiting);
        ata.clickAndWait(
                AccordionTextAffects.keepClicking_Xpath,
                AccordionTextAffects.keepClicking_Text);
    }

    @Test
    public void datePicker() {
        hp.openPageNeeded(Menu.datePicker_Xpath, DatePicker.tabName);
        hp.clickElement(DatePicker.pickButton_Xpath);
        hp.clickElement(DatePicker.datePickerSwitch_Xpath);
        dp.chooseYear();

        //get a month needed
        hp.clickElementFromList(DatePicker.monthList_Xpath, DatePicker.month);

        //get a day needed
        //collect a dayList without classes 'old day' and 'new day' and click the day needed
        hp.clickElementFromList(DatePicker.daysListFromActiveMonth_Xpath, DatePicker.day);

        //assert the day needed is chosen
        hp.clickElement(DatePicker.mainField_Xpath);
        assertThat(hp.getTextFromElement(DatePicker.dayPicked_Xpath)).isEqualTo(DatePicker.day);

        //assert the month and the year needed are chosen
        assertThat(hp.getTextFromElement(DatePicker.datePickerSwitch_Xpath))
                .contains(DatePicker.year)
                .contains(DatePicker.month);
        //to sea actual result
    }


    @Test
    public void fileUpload() {
        hp.openPageNeeded(Menu.fileUpload_Xpath, FileUpload.tabName);

        //send file path to an element with type 'file'
        hp.sendKeysToElement(FileUpload.chooseButton, fu.getAbsoluteFilePath());
        hp.clickElement(FileUpload.submitButton);
        assertThat(hp.getTextFromAlert()).isEqualTo("Your file has now been uploaded!");
        hp.alertAccept();
    }

    @Test
    public void autoComplete() {
        hp.openPageNeeded(Menu.autoComplete_Xpath, AutocompleteTextfield.tabName);
        hp.sendKeysToElement(
                AutocompleteTextfield.inputField_xPath,
                AutocompleteTextfield.letter
        );

        AutocompleteTextfield.AutocompleteResult result =
                actf.chooseElementNeeded();

        assertAll("Autocomplete results",
                () -> assertEquals(4, result.suggestions().size(),
                        "Expected exactly 4 suggestions"),
                () -> assertFalse(result.suggestions().contains(null),
                        "Suggestions must not contain null"),
                () -> assertEquals(4, result.highlightedLetters().size(),
                        "Expected exactly 4 highlighted letters"),
                () -> assertTrue(
                        result.highlightedLetters().stream()
                                .allMatch(AutocompleteTextfield.letter::equals),
                        "All highlighted letters must be L"
                ),
                () -> assertEquals(
                        AutocompleteTextfield.itemToChoose,
                        result.selectedItem(),
                        "Selected item must be Linguine"
                ),
                () -> assertFalse(
                        result.bodyText().contains(AutocompleteTextfield.itemToChoose),
                        "Selected item must not remain on the page after submit"
                )
        );
    }
}