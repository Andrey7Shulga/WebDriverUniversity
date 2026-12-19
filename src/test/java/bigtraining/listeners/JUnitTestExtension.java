package bigtraining.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import bigtraining.tests.BaseTest;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import java.io.ByteArrayInputStream;

// JUnit 5 extension for test lifecycle logging and failure screenshot attachment.
public class JUnitTestExtension
        implements BeforeTestExecutionCallback, TestWatcher, TestExecutionExceptionHandler {

    // Logger for recording test execution events.
    private static final Logger logger =
            LoggerFactory.getLogger(JUnitTestExtension.class);

    // Log the test name immediately before its execution.
    @Override
    public void beforeTestExecution(ExtensionContext context) {
        logger.info("Test started: {}", context.getDisplayName());
    }

    // Log successful test execution.
    @Override
    public void testSuccessful(ExtensionContext context) {
        logger.info("Test completed successfully: {}", context.getDisplayName());
    }

    // Log test failure together with the exception details.
    @Override
    public void testFailed(
            ExtensionContext context,
            Throwable cause
    ) {
        logger.error("Test failed: {}", context.getDisplayName(), cause);
    }

    // Log tests aborted before normal completion.
    @Override
    public void testAborted(
            ExtensionContext context,
            Throwable cause
    ) {
        logger.warn("Test aborted: {}", context.getDisplayName(), cause);
    }

    // Log disabled tests and the reason they were skipped, if available.
    @Override
    public void testDisabled(
            ExtensionContext context,
            java.util.Optional<String> reason
    ) {
        logger.info("Test skipped: {}. Reason: {}", context.getDisplayName(), reason.orElse("Not specified"));
    }

    // Capture and attach a screenshot to the Allure report when a test fails.
    @Override
    public void handleTestExecutionException(
            ExtensionContext context,
            Throwable throwable
    ) throws Throwable {

        Object testInstance = context.getRequiredTestInstance();

        // Capture a screenshot if the test instance extends BaseTest.
        if (testInstance instanceof BaseTest baseTest) {
            byte[] screenshot = baseTest.takeScreenshot();

            // Attach the screenshot to the Allure report if capture was successful.
            if (screenshot != null) {
                Allure.addAttachment(
                        "Failure screenshot",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png"
                );
            }
        }

        // Rethrow the original exception to preserve the test failure.
        throw throwable;
    }
}