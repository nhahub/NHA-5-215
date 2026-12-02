

import dataProviders.LoginDataProvider;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.ConfigReader;
import utils.TestConstants;

public class LoginTest extends BaseTest {

    private static final String INVENTORY_URL = ConfigReader.get("inventory.url");
    private static final String VALID_USER = ConfigReader.get("valid.username");
    private static final String VALID_PASS = ConfigReader.get("valid.password");

    @Test(priority = 1,
            description = "TC-Login-01 - Verify login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void validLogin() {
        login.login(VALID_USER, VALID_PASS);
        Assert.assertEquals(login.getCurrentUrl(), INVENTORY_URL);
    }

    @Test(priority = 2,
            description = "TC-Login-02 - Verify login with invalid username and valid password | "
                    + "TC-Login-03 - Verify login with valid username and invalid password | "
                    + "TC-Login-04 - Verify login with invalid credential | "
                    + "TC-Login-21 - Verify that Username and password are case-sensitive | "
                    + "TC-Login-24 - Verify that the login form safely handles SQL injection payloads "
                    + "and special characters without exposing system errors",
            dataProvider = "invalidCredentials",
            dataProviderClass = LoginDataProvider.class)
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithInvalidCredentials(String tcId, String user, String pass) {
        login.login(user, pass);
        Assert.assertEquals(login.getErrorMessage(), TestConstants.INVALID_CREDENTIALS_MSG);
    }

    @Test(priority = 3,
            description = "TC-Login-05 - Verify login with locked out user")
    @Severity(SeverityLevel.CRITICAL)
    public void lockedOutUser() {
        login.login("locked_out_user", VALID_PASS);
        Assert.assertEquals(login.getErrorMessage(), TestConstants.LOCKED_OUT_MSG);
    }

    @Test(priority = 4,
            description = "TC-Login-06 - Verify that the password is masked")
    @Severity(SeverityLevel.CRITICAL)
    public void passwordIsMasked() {
        login.typePassword(VALID_PASS);
        Assert.assertEquals(login.getPasswordFieldType(), TestConstants.PASSWORD_INPUT_TYPE);
    }

    @Test(priority = 5,
            description = "TC-Login-07 - Verify that placeholder texts Username and Password are clearly visible")
    @Severity(SeverityLevel.MINOR)
    public void placeholdersAreVisible() {
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(login.getUsernamePlaceholder(), TestConstants.USERNAME_PLACEHOLDER);
        soft.assertEquals(login.getPasswordPlaceholder(), TestConstants.PASSWORD_PLACEHOLDER);
        soft.assertAll();
    }

    @Test(priority = 6,
            description = "TC-Login-08 - Verify login with empty field")
    @Severity(SeverityLevel.MINOR)
    public void emptyFields() {
        login.clickLogin();
        Assert.assertEquals(login.getErrorMessage(), TestConstants.EMPTY_FIELDS_MSG);
    }

    @Test(priority = 7,
            description = "TC-Login-09 - Verify login with problem_user | "
                    + "TC-Login-11 - Verify login with error_user | "
                    + "TC-Login-12 - Verify login with visual_user",
            dataProvider = "otherValidUsers",
            dataProviderClass = LoginDataProvider.class)
    @Severity(SeverityLevel.NORMAL)
    public void loginWithOtherValidUsers(String tcId, String user) {
        login.login(user, VALID_PASS);
        Assert.assertEquals(login.getCurrentUrl(), INVENTORY_URL);
    }

    @Test(priority = 8,
            description = "TC-Login-22 - Verify that the user cannot navigate back to the login page "
                    + "using the browser back arrow after a successful login")
    @Severity(SeverityLevel.NORMAL)
    public void backButtonAfterLogin() {
        login.login(VALID_USER, VALID_PASS);
        login.goBack();
        Assert.assertEquals(login.getCurrentUrl(), INVENTORY_URL);
    }

    @Test(priority = 9,
            description = "TC-Login-25 - Verify login by pressing the Enter key")
    @Severity(SeverityLevel.NORMAL)
    public void loginWithEnterKey() {
        login.typeUsername(VALID_USER);
        login.typePassword(VALID_PASS);
        login.pressEnter();
        Assert.assertEquals(login.getCurrentUrl(), INVENTORY_URL);
    }
}