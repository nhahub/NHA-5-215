import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    //Locators
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessageContainer = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //Actions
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

    //Getters & State Checks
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
}