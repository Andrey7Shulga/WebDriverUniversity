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

public class JUnitTestExtension
        implements BeforeTestExecutionCallback, TestWatcher, TestExecutionExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(JUnitTestExtension.class);

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        logger.info("Test started: " + context.getDisplayName());
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        logger.info("Test completed successfully: " + context.getDisplayName());
    }

    @Override
    public void testFailed(
            ExtensionContext context,
            Throwable cause
    ) {
        logger.error(
                "Test failed: " + context.getDisplayName(),
                cause
        );
    }

    @Override
    public void testAborted(
            ExtensionContext context,
            Throwable cause
    ) {
        logger.warn(
                "Test aborted: " + context.getDisplayName(),
                cause
        );
    }

    @Override
    public void testDisabled(
            ExtensionContext context,
            java.util.Optional<String> reason
    ) {
        logger.info(
                "Test skipped: " + context.getDisplayName()
                        + ". Reason: " + reason.orElse("Not specified")
        );
    }

    @Override
    public void handleTestExecutionException(
            ExtensionContext context,
            Throwable throwable
    ) throws Throwable {

        Object testInstance = context.getRequiredTestInstance();

        if (testInstance instanceof BaseTest baseTest) {
            byte[] screenshot = baseTest.takeScreenshot();

            if (screenshot != null) {
                Allure.addAttachment(
                        "Failure screenshot",
                        "image/png",
                        new ByteArrayInputStream(screenshot),
                        ".png"
                );
            }
        }

        throw throwable;
    }
}