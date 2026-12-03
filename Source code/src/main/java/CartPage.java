import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.GeneralAssertions;
import utils.TestConstants;

public class CartPage extends BasePage {

    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By itemQuantities = By.className("cart_quantity");
    private final By checkoutButton = By.id("checkout");
    private final By increaseQuantityLocators = By.cssSelector(
            "[data-testid*='increase'], [aria-label*='increase'], .quantity-increase, .qty-plus, button[id*='increment']"
    );

    public CartPage(WebDriver driver) {
        super(driver);
    }

    private String toSlug(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }

    public void removeProductByName(String productName) {
        click(By.id("remove-" + toSlug(productName)));
    }

    public void clickCheckout() {
        click(checkoutButton);
    }

    public int getCartItemsCount() {
        return getCount(cartItems);
    }

    public boolean isProductInCart(String productName) {
        for (WebElement name : findAll(itemNames)) {
            if (name.getText().trim().equals(productName)) {
                return true;
            }
        }
        return false;
    }

    public String getProductQuantity(String productName) {
        for (WebElement item : findAll(cartItems)) {
            String title = item.findElement(itemNames).getText().trim();
            if (title.equals(productName)) {
                return item.findElement(itemQuantities).getText().trim();
            }
        }
        return "";
    }

    public String getProductPrice(String productName) {
        for (WebElement item : findAll(cartItems)) {
            String title = item.findElement(itemNames).getText().trim();
            if (title.equals(productName)) {
                return item.findElement(itemPrices).getText().trim();
            }
        }
        return "";
    }

    public boolean isCheckoutButtonReady() {
        return isElementDisplayed(checkoutButton) && isElementEnabled(checkoutButton);
    }

    public boolean isIncreaseQuantityButtonDisplayed() {
        for (WebElement el : findAll(increaseQuantityLocators)) {
            if (el.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    public void assertCartPageOpened() {
        GeneralAssertions.assertUrlContains(getCurrentUrl(), TestConstants.CART_URL_PART);
    }

    public void assertCheckoutPageOpened() {
        GeneralAssertions.assertUrlContains(getCurrentUrl(), TestConstants.CHECKOUT_STEP_ONE_URL_PART);
    }

    public void assertProductInCart(String productName) {
        Assert.assertTrue(isProductInCart(productName));
    }

    public void assertProductNotInCart(String productName) {
        Assert.assertFalse(isProductInCart(productName));
    }

    public void assertCartItemsCount(int expectedCount) {
        Assert.assertEquals(getCartItemsCount(), expectedCount);
    }

    public void assertProductQuantity(String productName, String expectedQuantity) {
        Assert.assertEquals(getProductQuantity(productName), expectedQuantity);
    }

    public void assertProductPrice(String productName, String expectedPrice) {
        Assert.assertEquals(getProductPrice(productName), expectedPrice);
    }

    public void assertCheckoutButtonReady() {
        Assert.assertTrue(isCheckoutButtonReady());
    }

    public void assertIncreaseQuantityButtonMissing() {
        Assert.assertFalse(
                isIncreaseQuantityButtonDisplayed(),
                "Known Bug: Cart page does not display an increase quantity (+) button");
    }
}