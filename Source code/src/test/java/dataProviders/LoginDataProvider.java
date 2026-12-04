package dataProviders;

import org.testng.annotations.DataProvider;
import utils.TestConstants;

public class LoginDataProvider {

    @DataProvider(name = "invalidCredentials")
    public static Object[][] invalidCredentials() {
        return new Object[][]{
                {"TC-Login-02", "wrong_user", TestConstants.VALID_PASS},
                {"TC-Login-03", TestConstants.VALID_USER, "wrong_sauce"},
                {"TC-Login-04", "wrong_user", "wrong_sauce"},
                {"TC-Login-21", TestConstants.VALID_USER.toUpperCase(), TestConstants.VALID_PASS.toUpperCase()},
                {"TC-Login-24", "' OR '1'='1", "' OR '1'='1"}
        };
    }

    @DataProvider(name = "otherValidUsers")
    public static Object[][] otherValidUsers() {
        return new Object[][]{
                {"TC-Login-09", TestConstants.PROBLEM_USER},
                {"TC-Login-11", TestConstants.ERROR_USER},
                {"TC-Login-12", TestConstants.VISUAL_USER}
        };
    }
}