import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utils.GeneralAssertions;
import utils.TestConstants;

public class LoginPage extends BasePage {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessageContainer = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void typeUsername(String username) {
        type(usernameInput, username);
    }

    public void typePassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void pressEnter() {
        find(passwordInput).sendKeys(Keys.ENTER);
    }

    public void login(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return getText(errorMessageContainer).trim();
    }

    public String getPasswordFieldType() {
        return getAttribute(passwordInput, "type");
    }

    public String getUsernamePlaceholder() {
        return getAttribute(usernameInput, "placeholder");
    }

    public String getPasswordPlaceholder() {
        return getAttribute(passwordInput, "placeholder");
    }

    public void assertOnInventoryPage() {
        GeneralAssertions.assertUrlEquals(getCurrentUrl(), TestConstants.INVENTORY_URL);
    }

    public void assertErrorMessage(String expectedMessage) {
        Assert.assertEquals(getErrorMessage(), expectedMessage);
    }

    public void assertInvalidCredentialsError() {
        assertErrorMessage(TestConstants.INVALID_CREDENTIALS_MSG);
    }

    public void assertLockedOutError() {
        assertErrorMessage(TestConstants.LOCKED_OUT_MSG);
    }

    public void assertEmptyFieldsError() {
        assertErrorMessage(TestConstants.EMPTY_FIELDS_MSG);
    }

    public void assertPasswordIsMasked() {
        Assert.assertEquals(getPasswordFieldType(), TestConstants.PASSWORD_INPUT_TYPE);
    }

    public void assertPlaceholders() {
        SoftAssert soft = new SoftAssert();
        soft.assertEquals(getUsernamePlaceholder(), TestConstants.USERNAME_PLACEHOLDER);
        soft.assertEquals(getPasswordPlaceholder(), TestConstants.PASSWORD_PLACEHOLDER);
        soft.assertAll();
    }
}