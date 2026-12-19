package bigtraining.pages;

import bigtraining.components.Helper;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.List;

public class ToDoList {

    private final Helper helper;

    public static final String tabName = "WebDriver | To Do List";
    public static final String nameToDelete = "Practice magic";
    public static final String newName = "New age";
    public static final String elementXpathToFindText = "//body";
    public static final String containerListXpath = "//ul/li";
    public static final String newElementFieldXpath = "//input";

    public ToDoList(Helper helper) {
        this.helper = helper;
    }

    public List<String> checkContainerSizeAndGetNamesList() {
        List<WebElement> containerList =
                helper.collectWebElementsList(containerListXpath);

        return containerList.stream()
                .map(WebElement::getText)
                .toList();
    }

    public String findNeededElementXpath(List<String> list, String nameToDelete) {
        List<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(nameToDelete)) {
                indexes.add(i + 1);
            }
        }

        if (indexes.isEmpty()) {
            throw new IllegalArgumentException(
                    "Element not found: " + nameToDelete
            );
        }

        if (indexes.size() > 1) {
            throw new IllegalStateException(
                    "Multiple elements found: " + nameToDelete
            );
        }

        return containerListXpath + "[" + indexes.getFirst() + "]";
    }
}