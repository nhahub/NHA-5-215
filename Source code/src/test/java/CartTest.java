import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestConstants;

public class CartTest extends BaseTest {

    @BeforeMethod
    public void setUpCartTest() {
        loginAsValidUser();
    }

    //Test Flow Helpers

    private void openBackpackDetails() {
        inventoryPage.openProductDetailsByTitle(TestConstants.BACKPACK_NAME);
        Assert.assertTrue(inventoryPage.getCurrentUrl().contains(TestConstants.INVENTORY_ITEM_URL_PART));
    }

    private void addBackpackAndOpenCart() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.openCart();
        Assert.assertTrue(cartPage.getCurrentUrl().contains(TestConstants.CART_URL_PART));
    }

    //Test Cases

    @Test(priority = 1,
            description = "Verify that the user can add a product in the cart from the product details page")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAddProductToCart() {
        openBackpackDetails();

        String expectedTitle = inventoryPage.getDetailsProductTitle();
        String expectedPrice = inventoryPage.getDetailsProductPrice();

        inventoryPage.clickDetailsAddToCart();

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1);
        Assert.assertTrue(inventoryPage.isDetailsRemoveButtonDisplayed());

        inventoryPage.openCart();
        Assert.assertTrue(cartPage.isProductInCart(expectedTitle));
        Assert.assertEquals(cartPage.getProductQuantity(expectedTitle), TestConstants.DEFAULT_ITEM_QUANTITY);
        Assert.assertEquals(cartPage.getProductPrice(expectedTitle), expectedPrice);
    }

    @Test(priority = 2,
            description = "Verify that the checkout button works correctly and redirects to the Checkout page")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyCheckoutButtonRedirectsToCheckout() {
        addBackpackAndOpenCart();

        Assert.assertTrue(cartPage.isCheckoutButtonReady());
        Assert.assertTrue(cartPage.isProductInCart(TestConstants.BACKPACK_NAME));

        cartPage.clickCheckout();
        Assert.assertTrue(cartPage.getCurrentUrl().contains(TestConstants.CHECKOUT_STEP_ONE_URL_PART));
    }

    @Test(priority = 3,
            description = "Verify that the user can remove a product from the cart")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyRemoveProductFromCart() {
        addBackpackAndOpenCart();
        Assert.assertTrue(cartPage.isProductInCart(TestConstants.BACKPACK_NAME));

        cartPage.removeProductByName(TestConstants.BACKPACK_NAME);

        Assert.assertFalse(cartPage.isProductInCart(TestConstants.BACKPACK_NAME));
        Assert.assertEquals(cartPage.getCartItemsCount(), 0);
    }

    @Test(priority = 4,
            description = "Bug - Verify cart page lacks an increase quantity (+) button")
    @Severity(SeverityLevel.NORMAL)
    public void verifyIncreaseQuantityButtonMissing() {
        addBackpackAndOpenCart();

        Assert.assertEquals(cartPage.getProductQuantity(TestConstants.BACKPACK_NAME), TestConstants.DEFAULT_ITEM_QUANTITY);
        Assert.assertFalse(
                cartPage.isIncreaseQuantityButtonDisplayed(),
                "Known Bug: Cart page does not display an increase quantity (+) button"
        );
    }
}