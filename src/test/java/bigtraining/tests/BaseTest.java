package bigtraining.tests;

import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.WebDriverWait;
import bigtraining.components.Helper;
import bigtraining.components.JSExecutor;
import bigtraining.pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;


public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Helper hp;
    protected JSExecutor jsExecutor;
    protected ContactUs cu;
    protected ToDoList tdl;
    protected DropD_CheckB_RadioB dcr;
    protected DatePicker dp;
    protected AccordionTextAffects ata;
    protected AutocompleteTextfield actf;
    protected FileUpload fu;

    protected final String url = "http://webdriveruniversity.com/index.html";


    @BeforeEach
    public void beforeEach() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Disable implicit wait to avoid unpredictable delays when combined with explicit waits.
        // Use WebDriverWait for controlled, condition-based element synchronization.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));

        hp = new Helper(driver, wait);
        jsExecutor = new JSExecutor(driver, wait);
        cu = new ContactUs(driver, wait);
        tdl = new ToDoList(hp);
        dcr = new DropD_CheckB_RadioB(driver, wait);
        dp = new DatePicker(driver, wait);
        ata = new AccordionTextAffects(wait);
        actf = new AutocompleteTextfield(wait);
        fu = new FileUpload();

        driver.get(url);
    }

    @AfterEach
    public void afterEach() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public byte[] takeScreenshot() {
        if (driver instanceof TakesScreenshot screenshotDriver) {
            return screenshotDriver.getScreenshotAs(OutputType.BYTES);
        }
        return null;
    }
}
