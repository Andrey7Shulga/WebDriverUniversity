package bigtraining.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

public class JUnitTestExtension
        implements BeforeTestExecutionCallback, TestWatcher {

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
}
