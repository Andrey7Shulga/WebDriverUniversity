package bigtraining.pages;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Objects;

public class FileUpload {

    public static final String tabName = "File Upload";
    public static final String chooseButton = "//input[@type='file']";
    public static final String submitButton = "//*[@id='submit-button']";

    private static final String FILE_NAME = "fileToUpload.txt";

    public String getAbsoluteFilePath() {
        try {
            return Path.of(
                    Objects.requireNonNull(
                            getClass().getClassLoader().getResource(FILE_NAME),
                            "File not found: " + FILE_NAME
                    ).toURI()
            ).toString();
        } catch (URISyntaxException e) {
            throw new IllegalStateException("Unable to resolve file: " + FILE_NAME, e);
        }
    }
}