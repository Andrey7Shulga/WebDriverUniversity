
package dataprovider;

import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

public class ContactUsDataProvider {

    public static Stream<Arguments> submitToUs() {
        return Stream.of(
                // All fields valid
                Arguments.of(
                        "Chris", "Boil", "1@hotmail.com", "Hello, World",
                        "Thank You for your Message!", ""
                ),

                // One required field is missing
                Arguments.of(
                        "", "Boil", "1@hotmail.com", "Hello, World",
                        "Error: all fields are required", ""
                ),
                Arguments.of(
                        "Chris", "", "1@hotmail.com", "Hello, World",
                        "Error: all fields are required", ""
                ),
                Arguments.of(
                        "Chris", "Boil", "", "Hello, World",
                        "Error: all fields are required", ""
                ),
                Arguments.of(
                        "Chris", "Boil", "1@hotmail.com", "",
                        "Error: all fields are required", ""
                ),

                // Invalid email
                Arguments.of(
                        "Chris", "Boil", "@asz", "Hello, World",
                        "Error: Invalid email address", ""
                ),

                // Invalid email and one required field is missing
                Arguments.of(
                        "", "Boil", "1@", "Hello, World",
                        "Error: all fields are required", "Error: Invalid email address"
                ),
                Arguments.of(
                        "Chris", "", "1@", "Hello, World",
                        "Error: all fields are required", "Error: Invalid email address"
                ),
                Arguments.of(
                        "Chris", "Boil", "1@", "",
                        "Error: all fields are required", "Error: Invalid email address"
                ),

                // All fields are missing
                Arguments.of(
                        "", "", "", "",
                        "Error: all fields are required", "Error: Invalid email address"
                )
        );
    }
}
