import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.DriverFactory;
import utils.ScreenshotUtils;
import utils.TestConstants;

public class BaseTest {

    protected WebDriver driver;
    protected LoginPage login;
    protected InventoryPage inventoryPage;
    protected CartPage cartPage;
    protected CheckoutPage checkoutPage;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createChromeDriver();
        driver.get(TestConstants.BASE_URL);

        login = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    protected void loginAs(String username, String password) {
        if (!TestConstants.BASE_URL.equals(driver.getCurrentUrl())) {
            driver.get(TestConstants.BASE_URL);
        }
        login.login(username, password);
        inventoryPage.waitUntilLoaded();
    }

    protected void loginAsValidUser() {
        loginAs(TestConstants.VALID_USER, TestConstants.VALID_PASS);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && driver != null) {
            ScreenshotUtils.takeScreenshot(driver, result.getName());
        }
        if (driver != null) {
            driver.quit();
        }
    }
}