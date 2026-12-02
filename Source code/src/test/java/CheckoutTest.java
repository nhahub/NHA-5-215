import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestConstants;

public class CheckoutTest extends BaseTest {

    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void loginToApplication() {
        login.login(
                TestConstants.VALID_USER,
                TestConstants.VALID_PASS);

        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    @Test(
            priority = 1,
            description =
                    "TC_CHK_001 - Checkout overview matches cart items")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyCheckoutOverviewMatchesCartItems() {

        inventoryPage.addProductToCartByName(
                TestConstants.BACKPACK_NAME);

        inventoryPage.openCart();
        cartPage.clickCheckout();
        checkoutPage.fillCustomerInformation(
                TestConstants.FIRST_NAME,
                TestConstants.LAST_NAME,
                TestConstants.POSTAL_CODE);

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getProductName(),
                TestConstants.BACKPACK_NAME);

        Assert.assertEquals(
                checkoutPage.getProductPrice(),
                TestConstants.BACKPACK_PRICE);

        Assert.assertEquals(
                checkoutPage.getQuantity(),
                TestConstants.BACKPACK_QUANTITY);

        Assert.assertEquals(
                checkoutPage.getItemTotalValue(),
                29.99);

        double expectedTotal =
                checkoutPage.getItemTotalValue()
                        + checkoutPage.getTaxValue();

        Assert.assertEquals(
                checkoutPage.getTotalValue(),
                expectedTotal);
    }

    @Test(
            priority = 2,
            description =
                    "TC_CHK_088 - Empty customer information is rejected")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyEmptyCustomerInformationRejected() {

        inventoryPage.addProductToCartByName(
                TestConstants.BACKPACK_NAME);

        inventoryPage.openCart();

        cartPage.clickCheckout();

        checkoutPage.clickContinue();

        Assert.assertEquals(
                checkoutPage.getErrorMessage(),
                TestConstants.FIRST_NAME_REQUIRED_ERROR);
    }

    @Test(
            priority = 3,
            description =
                    "TC_CHK_019 - Finish completes checkout successfully")
    @Severity(SeverityLevel.CRITICAL)
    public void finishCheckoutSuccessfully() {

        inventoryPage.addProductToCartByName(
                TestConstants.BACKPACK_NAME);

        inventoryPage.openCart();

        cartPage.clickCheckout();

        checkoutPage.fillCustomerInformation(
                TestConstants.FIRST_NAME,
                TestConstants.LAST_NAME,
                TestConstants.POSTAL_CODE);

        checkoutPage.clickContinue();

        checkoutPage.clickFinish();

        Assert.assertEquals(
                checkoutPage.getSuccessMessage(),
                TestConstants.ORDER_SUCCESS_MESSAGE);

        Assert.assertTrue(
                checkoutPage.isBackHomeDisplayed());
    }
}