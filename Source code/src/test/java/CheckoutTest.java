import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;
import utils.TestConstants;

public class CheckoutTest extends LoggedInBaseTest {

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

        checkoutPage.assertProductName(TestConstants.BACKPACK_NAME);
        checkoutPage.assertProductPrice(TestConstants.BACKPACK_PRICE);
        checkoutPage.assertQuantity(TestConstants.BACKPACK_QUANTITY);
        checkoutPage.assertItemTotal(29.99);
        checkoutPage.assertTotalEqualsItemTotalPlusTax();
    }

    @Test(
            priority = 2,
            description =
                    "TC_CHK_005 - Empty customer information is rejected")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyEmptyCustomerInformationRejected() {

        inventoryPage.addProductToCartByName(
                TestConstants.BACKPACK_NAME);

        inventoryPage.openCart();

        cartPage.clickCheckout();

        checkoutPage.clickContinue();

        checkoutPage.assertErrorMessage(TestConstants.FIRST_NAME_REQUIRED_ERROR);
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

        checkoutPage.assertSuccessMessage(TestConstants.ORDER_SUCCESS_MESSAGE);
        checkoutPage.assertBackHomeButtonDisplayed();
    }
}
