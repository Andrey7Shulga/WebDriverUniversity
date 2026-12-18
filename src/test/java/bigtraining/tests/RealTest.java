package bigtraining.tests;

import bigtraining.components.Menu;
import bigtraining.listeners.JUnitTestExtension;
import bigtraining.pages.*;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebElement;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(JUnitTestExtension.class)
public class RealTest extends BaseTest {

    private void step(String name, Runnable action) {
        Allure.step(name, action::run);
    }

    @Test
    public void testContactUsPage() {
        step("Open Contact Us page",
                () -> hp.openPageNeeded(Menu.contact_usXpath, ContactUs.tabName));

        step("Fill in contact form", cu::typeData);

        step("Verify entered contact data", () ->
                assertAll(
                        () -> assertEquals("Chris", cu.getAttribute(ContactUs.fnameXpath, "value")),
                        () -> assertEquals("Boil", cu.getAttribute(ContactUs.lnameXpath, "value")),
                        () -> assertEquals("1@hotmail.com", cu.getAttribute(ContactUs.emailXpath, "value")),
                        () -> assertEquals("Hello, World", cu.getAttribute(ContactUs.commentsXpath, "value"))
                )
        );

        step("Reset contact form", () ->
                hp.clickElement(ContactUs.resetButtonXpath));

        step("Verify contact form fields are empty", () ->
                assertAll(
                        () -> assertEquals("", cu.getAttribute(ContactUs.fnameXpath, "value")),
                        () -> assertEquals("", cu.getAttribute(ContactUs.lnameXpath, "value")),
                        () -> assertEquals("", cu.getAttribute(ContactUs.emailXpath, "value")),
                        () -> assertEquals("", cu.getAttribute(ContactUs.commentsXpath, "value"))
                )
        );

        step("Fill in contact form for submission", cu::typeData);

        step("Submit contact form", () ->
                hp.clickElement(ContactUs.submitButtonXpath));

        step("Verify successful form submission", () ->
                assertThat(hp.getTextFromElement(ContactUs.validMessageXpath))
                        .isEqualTo(ContactUs.validMessage));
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
        step("Open Contact Us page",
                () -> hp.openPageNeeded(Menu.contact_usXpath, ContactUs.tabName));

        step("Fill in contact form with parameterized data",
                () -> cu.typeDataProvider(fNameValue, lNameValue, emailValue, commentsValue));

        step("Submit contact form",
                () -> hp.clickElement(ContactUs.submitButtonXpath));

        step("Verify submission messages", () -> {
            assertTrue(hp.bodyGetTextToCompare(message));

            if (!messageTwo.isBlank()) {
                assertTrue(hp.bodyGetTextToCompare(messageTwo));
            }
        });
    }

    @Test
    public void buttonsClickTest() {
        step("Open Button Clicks page",
                () -> hp.openPageNeeded(Menu.button_clicks_usXpath, ButtonClick.tabName));

        step("Perform move and click action",
                () -> hp.actionMoveAndClickElement(ButtonClick.ActionMoveClickButton_Xpath));

        step("Verify move and click result",
                () -> assertThat(hp.getTextFromElement(ButtonClick.passTextXpath))
                        .isEqualTo(ButtonClick.passText));

        step("Close move and click popup",
                () -> hp.clickElement(ButtonClick.CloseButton));

        step("Click WebElement button",
                () -> hp.clickElement(ButtonClick.webElementClickButton_Xpath));

        step("Verify WebElement click result",
                () -> assertThat(hp.getTextFromElement(ButtonClick.webPassTextXpath))
                        .isEqualTo(ButtonClick.webPassText));

        step("Close WebElement popup",
                () -> hp.clickElement(ButtonClick.webCloseButton));

        step("Click button using JavaScript",
                () -> jsExecutor.clickOnElement("#button2"));

        step("Verify JavaScript click result",
                () -> assertThat(hp.getTextFromElement(ButtonClick.jsPassTextXpath))
                        .isEqualTo(ButtonClick.jsPassText));

        step("Close JavaScript popup",
                () -> hp.clickElement(ButtonClick.jsCloseButton));
    }

    @Test
    public void toDoList() {
        step("Open To Do List page",
                () -> hp.openPageNeeded(Menu.toDoList_click_Xpath, ToDoList.tabName));

        List<String> containerNames = tdl.checkContainerSizeAndGetNamesList();
        List<String> initialContainerNames = containerNames;

        step("Verify initial list contains three items",
                () -> assertThat(initialContainerNames).hasSize(3));

        String elementToDeleteXpath =
                tdl.findNeededElementXpath(containerNames, ToDoList.nameToDelete);

        step("Delete an item from the list", () -> {
            hp.hoverAnElementNeeded(elementToDeleteXpath);
            hp.clickElement(elementToDeleteXpath + "/span/i");
            hp.waitUntilElementsValueIsAbsence(
                    ToDoList.elementXpathToFindText,
                    ToDoList.nameToDelete
            );
        });

        containerNames = tdl.checkContainerSizeAndGetNamesList();
        List<String> containerNamesAfterDeletion = containerNames;

        step("Verify two items remain after deletion",
                () -> assertThat(containerNamesAfterDeletion).hasSize(2));

        step("Add a new item to the list", () -> {
            hp.typeAndSubmitNewElement(ToDoList.newElementFieldXpath, ToDoList.newName);
            hp.waitUntilElementIsPresented(
                    ToDoList.elementXpathToFindText,
                    ToDoList.newName
            );
        });

        containerNames = tdl.checkContainerSizeAndGetNamesList();
        List<String> containerNamesAfterAddition = containerNames;

        step("Verify list contains three items after addition",
                () -> assertThat(containerNamesAfterAddition).hasSize(3));
    }

    @Test
    public void dropdownBlock() {
        step("Open Dropdown, Checkbox and Radio Button page",
                () -> hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName));

        step("Select dropdown options and verify selected values", () -> {
            hp.selectDropDownElement(DropD_CheckB_RadioB.ddmFirstXpath, "sql");
            hp.selectDropDownElement(DropD_CheckB_RadioB.ddmSecondXpath, "junit");
            hp.selectDropDownElement(DropD_CheckB_RadioB.ddmThirdXpath, "css");

            hp.waitUntilElementIsPresented(DropD_CheckB_RadioB.ddmAreaXpath, "SQL");
            hp.waitUntilElementIsPresented(DropD_CheckB_RadioB.ddmAreaXpath, "JUnit");
            hp.waitUntilElementIsPresented(DropD_CheckB_RadioB.ddmAreaXpath, "CSS");
        });
    }

    @Test
    public void checkboxBlock() {
        step("Open Dropdown, Checkbox and Radio Button page",
                () -> hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName));

        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.checkBoxesCommonXpath);

        step("Verify four checkboxes are displayed",
                () -> assertThat(abc).hasSize(4));

        List<Boolean> selectedStates = hp.deselectAllElementsFromList(
                abc,
                DropD_CheckB_RadioB.checkBoxesCommonXpath,
                DropD_CheckB_RadioB.checkBoxesEndXpath);

        step("Verify all checkboxes are deselected",
                () -> assertThat(selectedStates).containsOnly(false));

        step("Select Option 2 and Option 4",
                () -> dcr.selectNeededElements(abc, "Option 2", "Option 4"));

        List<WebElement> checkBoxes = hp.collectWebElementsList(
                DropD_CheckB_RadioB.checkBoxesCommonXpath + "//input"
        );

        List<Boolean> selectedStatesAfterSelection = checkBoxes.stream()
                .map(WebElement::isSelected)
                .toList();

        step("Verify selected checkbox states",
                () -> assertThat(selectedStatesAfterSelection)
                        .containsExactly(false, true, false, true));
    }

    @Test
    public void radioButtonsBlock() {
        step("Open Dropdown, Checkbox and Radio Button page",
                () -> hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName));

        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.radioButtonsCommonXpath);

        step("Verify five radio buttons are displayed",
                () -> assertThat(abc).hasSize(5));

        List<List<Boolean>> selectedStates = dcr.activateRadioButtons(abc);

        step("Verify radio button selection states", () -> {
            assertThat(selectedStates).hasSize(abc.size());

            for (int i = 0; i < selectedStates.size(); i++) {
                assertThat(selectedStates.get(i))
                        .hasSize(abc.size())
                        .containsOnlyOnce(true);

                assertThat(selectedStates.get(i).get(i)).isTrue();
            }
        });
    }

    @Test
    public void radioButtonsDisabledBlock() {
        step("Open Dropdown, Checkbox and Radio Button page",
                () -> hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName));

        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.rbDisablebCommonXpath);

        step("Verify three radio buttons are displayed",
                () -> assertThat(abc).hasSize(3));

        List<String> values = hp.clickEnabledElementsAndCollectValues(abc);

        step("Verify disabled radio button cannot be selected",
                () -> assertThat(values)
                        .hasSize(2)
                        .doesNotContain("cabbage"));
    }

    @Test
    public void dropDownWithDisabledElement() {
        step("Open Dropdown, Checkbox and Radio Button page",
                () -> hp.openPageNeeded(Menu.dropCheckRadio_click_Xpath, DropD_CheckB_RadioB.tabName));

        List<WebElement> abc = hp.collectWebElementsList(
                DropD_CheckB_RadioB.ddDisablebCommonXpath + "/option");

        step("Verify four dropdown options are displayed",
                () -> assertThat(abc).hasSize(4));

        List<String> values = hp.clickEnabledElementsAndCollectValues(abc);

        step("Verify disabled dropdown option cannot be selected",
                () -> assertThat(values)
                        .hasSize(3)
                        .doesNotContain("orange"));
    }

    @Test
    public void actions() {
        step("Open Actions page",
                () -> hp.openPageNeeded(Menu.actions_Xpath, ActionsTest.tabName));

        step("Perform drag and drop action", () -> {
            hp.dragAndDropTest(ActionsTest.dropFromXpath, ActionsTest.dropToXpath);
            hp.waitUntilElementIsPresented(ActionsTest.dropToXpath, "Dropped!");
        });

        step("Perform double-click action", () -> {
            hp.doubleClickTest(ActionsTest.doubleClickXpath);
            hp.waitAttributeToHaveValue(
                    ActionsTest.doubleClickXpath,
                    "class",
                    "div-double-click double"
            );
        });

        step("Click left hover link and verify alert", () -> {
            hp.hoverAnElementNeeded(ActionsTest.hoverLeftXpath);
            hp.clickElement(ActionsTest.leftLinkXpath);

            assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
            hp.alertAccept();
        });

        step("Click center hover link and verify alert", () -> {
            hp.hoverAnElementNeeded(ActionsTest.hoverCenterXpath);
            hp.clickElement(ActionsTest.centerLinkXpath);

            assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
            hp.alertAccept();
        });

        List<WebElement> abc = hp.collectWebElementsList(
                ActionsTest.rightLinksListXpath);

        step("Verify two links are displayed in the right hover element",
                () -> assertThat(abc).hasSize(2));

        step("Click first right link and verify alert", () -> {
            hp.hoverAnElementNeeded(ActionsTest.hoverRightXpath);
            abc.getFirst().click();

            assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
            hp.alertAccept();
        });

        step("Click second right link and verify alert", () -> {
            hp.hoverAnElementNeeded(ActionsTest.hoverRightXpath);
            abc.get(1).click();

            assertThat(hp.getTextFromAlert()).isEqualTo(ActionsTest.alertMessage);
            hp.alertAccept();
        });

        step("Perform click and hold action and verify result", () -> {
            hp.clickAndHoldTest(ActionsTest.clickAndHoldXpath);
            String text = hp.getTextFromElement(ActionsTest.clickAndHoldXpath);
            assertThat(text).contains("Well done!");
        });
    }

    @Test
    public void closePopupsAndAlerts() {
        step("Open Popup and Alerts page",
                () -> hp.openPageNeeded(Menu.popUpAlerts_Xpath, PopUpAlerts.tabName));

        step("Accept JavaScript alert", () -> {
            hp.clickElement(PopUpAlerts.javaScriptAlertButton);
            hp.alertAccept();
        });

        step("Open and close modal popup", () -> {
            hp.clickElement(PopUpAlerts.modalPopupButton);
            hp.clickElement(PopUpAlerts.modalAlertClose);
        });

        step("Dismiss JavaScript confirmation and verify message", () -> {
            hp.clickElement(PopUpAlerts.javaScriptConfBoxButton);
            hp.alertDismiss();

            String message = hp.getTextFromElement(PopUpAlerts.javaScriptConfBoxMessage);
            assertThat(message).isEqualTo("You pressed Cancel!");
        });

        step("Complete AJAX loader interaction and close popup", () -> {
            hp.clickElement(PopUpAlerts.ajaxLoaderButton);
            hp.clickElement(PopUpAlerts.ajaxAnswerButton);
            hp.clickElement(PopUpAlerts.modalAlertClose);
        });
    }

    @Test
    public void appearDisappearText() {
        step("Open Accordion Text Effects page",
                () -> hp.openPageNeeded(Menu.appearDisappearText_Xpath, AccordionTextAffects.tabName));

        step("Expand Manual Testing section",
                () -> ata.clickAndWait(
                        AccordionTextAffects.manualTesting_Xpath,
                        AccordionTextAffects.manualTesting_Text));

        step("Expand Cucumber BDD section",
                () -> ata.clickAndWait(
                        AccordionTextAffects.cucumberBDD_Xpath,
                        AccordionTextAffects.cucumberBDD_Text));

        step("Expand Automation Testing section",
                () -> ata.clickAndWait(
                        AccordionTextAffects.automationTesting_Xpath,
                        AccordionTextAffects.automationTesting_Text));

        step("Wait for hidden text area content",
                () -> hp.waitUntilElementIsPresented(
                        AccordionTextAffects.hiddenTextArea_Xpath,
                        AccordionTextAffects.textForWaiting));

        step("Expand Keep Clicking section",
                () -> ata.clickAndWait(
                        AccordionTextAffects.keepClicking_Xpath,
                        AccordionTextAffects.keepClicking_Text));
    }

    @Test
    public void datePicker() {
        step("Open Date Picker page",
                () -> hp.openPageNeeded(Menu.datePicker_Xpath, DatePicker.tabName));

        step("Open date picker",
                () -> hp.clickElement(DatePicker.pickButton_Xpath));

        step("Switch to year selection and choose year",
                () -> {
                    hp.clickElement(DatePicker.datePickerSwitch_Xpath);
                    dp.chooseYear();
                });

        step("Select required month",
                () -> hp.clickElementFromList(DatePicker.monthList_Xpath, DatePicker.month));

        step("Select required day",
                () -> hp.clickElementFromList(
                        DatePicker.daysListFromActiveMonth_Xpath,
                        DatePicker.day));

        step("Verify selected day",
                () -> {
                    hp.clickElement(DatePicker.mainField_Xpath);
                    assertThat(hp.getTextFromElement(DatePicker.dayPicked_Xpath))
                            .isEqualTo(DatePicker.day);
                });

        step("Verify selected month and year",
                () -> assertThat(hp.getTextFromElement(DatePicker.datePickerSwitch_Xpath))
                        .contains(DatePicker.year)
                        .contains(DatePicker.month));
    }

    @Test
    public void fileUpload() {
        step("Open File Upload page",
                () -> hp.openPageNeeded(Menu.fileUpload_Xpath, FileUpload.tabName));

        step("Upload file and verify upload confirmation", () -> {
            hp.sendKeysToElement(FileUpload.chooseButton, fu.getAbsoluteFilePath());
            hp.clickElement(FileUpload.submitButton);

            assertThat(hp.getTextFromAlert())
                    .isEqualTo("Your file has now been uploaded!");

            hp.alertAccept();
        });
    }

    @Test
    public void autoComplete() {
        step("Open Autocomplete page",
                () -> hp.openPageNeeded(Menu.autoComplete_Xpath, AutocompleteTextfield.tabName));

        step("Enter search text",
                () -> hp.sendKeysToElement(
                        AutocompleteTextfield.inputField_xPath,
                        AutocompleteTextfield.letter
                ));

        AutocompleteTextfield.AutocompleteResult result = actf.chooseElementNeeded();

        step("Verify autocomplete suggestions and selected item", () ->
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
                )
        );
    }
}