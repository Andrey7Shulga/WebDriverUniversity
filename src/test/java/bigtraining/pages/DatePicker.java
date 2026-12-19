package bigtraining.pages;

import bigtraining.components.Helper;

public class DatePicker {

    private final Helper helper;

    public static final String tabName = "WebDriver | Datepicker";
    public static final String year = "2044";
    public static final String month = "Oct";
    public static final String day = "19";

    public static final String mainField_Xpath = "//input";
    private static final String dateArea_Xpath = "//*[@id='datepicker']";
    public static final String pickButton_Xpath = dateArea_Xpath + "//i";
    private static final String dropDownMenu_Xpath = "//*[@style='display: block;']";
    public static final String datePickerSwitch_Xpath = dropDownMenu_Xpath + "//th[@class='datepicker-switch']";

    public static final String monthList_Xpath = dropDownMenu_Xpath + "//span[contains(@class, 'month')]";

    public static final String daysListFromActiveMonth_Xpath = "//*[@class='datepicker-days']//td[not(@class='old day' or @class='new day')]";
    public static final String dayPicked_Xpath = "//*[@class='datepicker-days']//td[@class='active day']";

    private static final String prevButton_Xpath = dropDownMenu_Xpath + "//th[@class='prev']";
    private static final String nextButton_Xpath = dropDownMenu_Xpath + "//th[@class='next']";

    public DatePicker(Helper helper) {
        this.helper = helper;
    }

    public void chooseYear() {
        int targetYear = Integer.parseInt(year);
        int currentYear = Integer.parseInt(getYearFromElement());

        while (currentYear != targetYear) {
            if (currentYear > targetYear) {
                helper.clickElement(prevButton_Xpath);
            } else {
                helper.clickElement(nextButton_Xpath);
            }

            int updatedYear = Integer.parseInt(getYearFromElement());

            if (updatedYear == currentYear) {
                throw new IllegalStateException(
                        "DatePicker year did not change. Current year: " + currentYear
                );
            }

            currentYear = updatedYear;
        }
    }

    private String getYearFromElement () {
        return helper.getTextFromElement(datePickerSwitch_Xpath);
    }
}