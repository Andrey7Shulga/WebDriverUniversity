package bigtraining.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUs {
    private final WebDriver driver;
    private final WebDriverWait wait;
    public static final String fnameXpath = "//*[@name='first_name']";
    public static final String lnameXpath = "//*[@name='last_name']";
    public static final String emailXpath = "//*[@name='email']";
    public static final String commentsXpath = "//*[@name='message']";
    private final String fnameValue = "Chris";
    private final String lnameValue = "Boil";
    private final String emailValue = "1@hotmail.com";
    private final String commentsValue = "Hello, World";
    public static final String tabName = "WebDriver | Contact Us";
    public static final String resetButtonXpath = "//*[@type='reset']";
    public static final String submitButtonXpath = "//*[@type='submit']";
    public static final String validMessageXpath = "//div[@id='contact_reply']/h1";
    public static final String validMessage = "Thank You for your Message!";

    public ContactUs(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void typeData () {
        setValue(fnameXpath, fnameValue);
        setValue(lnameXpath, lnameValue);
        setValue(emailXpath, emailValue);
        setValue(commentsXpath, commentsValue);
    }

    public void typeDataProvider (String fnameValue, String lnameValue, String emailValue, String commentsValue) {
        setValue(fnameXpath, fnameValue);
        setValue(lnameXpath, lnameValue);
        setValue(emailXpath, emailValue);
        setValue(commentsXpath, commentsValue);
    }

    public void setValue(String xpath, String val) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
        );
        element.clear();
        element.sendKeys(val);
    }

    public String getAttribute(String xpath, String atr) {
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath(xpath))
        );
        return element.getAttribute(atr);
    }
}