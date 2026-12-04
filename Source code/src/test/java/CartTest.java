import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;
import utils.TestConstants;

public class CartTest extends LoggedInBaseTest {

    @Test(priority = 1,
            description = "Verify that the user can add a product in the cart from the product details page")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAddProductToCart() {
        inventoryPage.openProductDetailsByTitle(TestConstants.BACKPACK_NAME);
        inventoryPage.assertProductDetailsPageOpened();

        String expectedTitle = inventoryPage.getDetailsProductTitle();
        String expectedPrice = inventoryPage.getDetailsProductPrice();

        inventoryPage.clickDetailsAddToCart();

        inventoryPage.assertCartBadgeCount(1);
        inventoryPage.assertDetailsRemoveButtonDisplayed();

        inventoryPage.openCart();
        cartPage.assertProductInCart(expectedTitle);
        cartPage.assertProductQuantity(expectedTitle, TestConstants.DEFAULT_ITEM_QUANTITY);
        cartPage.assertProductPrice(expectedTitle, expectedPrice);
    }

    @Test(priority = 2,
            description = "Verify that the checkout button works correctly and redirects to the Checkout page")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyCheckoutButtonRedirectsToCheckout() {
        inventoryPage.addProductAndOpenCart(TestConstants.BACKPACK_NAME);
        cartPage.assertCartPageOpened();

        cartPage.assertCheckoutButtonReady();
        cartPage.assertProductInCart(TestConstants.BACKPACK_NAME);

        cartPage.clickCheckout();
        cartPage.assertCheckoutPageOpened();
    }

    @Test(priority = 3,
            description = "Verify that the user can remove a product from the cart")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyRemoveProductFromCart() {
        inventoryPage.addProductAndOpenCart(TestConstants.BACKPACK_NAME);
        cartPage.assertCartPageOpened();
        cartPage.assertProductInCart(TestConstants.BACKPACK_NAME);

        cartPage.removeProductByName(TestConstants.BACKPACK_NAME);

        cartPage.assertProductNotInCart(TestConstants.BACKPACK_NAME);
        cartPage.assertCartItemsCount(0);
    }

    @Test(priority = 4,
            description = "Bug - Verify cart page lacks an increase quantity (+) button")
    @Severity(SeverityLevel.NORMAL)
    public void verifyIncreaseQuantityButtonMissing() {
        inventoryPage.addProductAndOpenCart(TestConstants.BACKPACK_NAME);
        cartPage.assertCartPageOpened();

        cartPage.assertProductQuantity(TestConstants.BACKPACK_NAME, TestConstants.DEFAULT_ITEM_QUANTITY);
        cartPage.assertIncreaseQuantityButtonMissing();
    }
}