package utilities;

/**
 * Utility class for retrieving environment-specific URLs.
 * Supports execution against QA, UAT, and PROD environments.
 */
public class EnvironmentUtils {

    /**
     * Private constructor to prevent instantiation.
     */
    private EnvironmentUtils() {
    }

    /**
     * Returns the application URL based on the environment
     * configured in config.properties.
     *
     * Supported environments:
     * qa
     * uat
     * prod
     *
     * @return Environment-specific URL
     * @throws RuntimeException if environment is invalid
     */
    public static String getEnvironmentUrl() {

        // Store text data that will be processed by the program logic.
        String environment =
                ConfigReader.getProperty("environment");

        switch (environment.toLowerCase()) {

        case "qa":
            // Return the final result back to the caller.
            return ConfigReader.getProperty("qaUrl");

        case "uat":
            // Return the final result back to the caller.
            return ConfigReader.getProperty("uatUrl");

        case "prod":
            // Return the final result back to the caller.
            return ConfigReader.getProperty("prodUrl");

        default:

            throw new RuntimeException(
                    "Invalid Environment: "
                    + environment);
        }
    }
}
