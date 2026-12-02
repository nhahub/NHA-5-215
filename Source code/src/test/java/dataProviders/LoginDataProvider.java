package dataProviders;

import org.testng.annotations.DataProvider;
import utils.ConfigReader;

public class LoginDataProvider {

    private static final String VALID_USER = ConfigReader.get("valid.username");
    private static final String VALID_PASS = ConfigReader.get("valid.password");

    @DataProvider(name = "invalidCredentials")
    public static Object[][] invalidCredentials() {
        return new Object[][]{
                {"TC-Login-02", "wrong_user", VALID_PASS},
                {"TC-Login-03", VALID_USER, "wrong_sauce"},
                {"TC-Login-04", "wrong_user", "wrong_sauce"},
                {"TC-Login-21", VALID_USER.toUpperCase(), VALID_PASS.toUpperCase()},
                {"TC-Login-24", "' OR '1'='1", "' OR '1'='1"}
        };
    }

    @DataProvider(name = "otherValidUsers")
    public static Object[][] otherValidUsers() {
        return new Object[][]{
                {"TC-Login-09", "problem_user"},
                {"TC-Login-11", "error_user"},
                {"TC-Login-12", "visual_user"}
        };
    }
}