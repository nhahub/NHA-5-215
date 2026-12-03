import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import utils.GeneralAssertions;
import utils.TestConstants;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    private final By inventoryContainer = By.id("inventory_container");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By sortDropdown = By.className("product_sort_container");

    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By closeMenuButton = By.id("react-burger-cross-btn");
    private final By menuWrap = By.className("bm-menu-wrap");
    private final By resetAppLink = By.id("reset_sidebar_link");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By aboutLink = By.id("about_sidebar_link");

    private final By inventoryItems = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By itemImages = By.cssSelector(".inventory_item_img img");

    private final By detailsTitle = By.className("inventory_details_name");
    private final By detailsPrice = By.className("inventory_details_price");
    private final By detailsAddToCartBtn = By.cssSelector("button[id^='add-to-cart']");
    private final By detailsRemoveBtn = By.cssSelector("button[id^='remove']");

    private final By footer = By.className("footer");
    private final By twitterLink = By.cssSelector(".social_twitter a, .social_x a");
    private final By facebookLink = By.cssSelector(".social_facebook a");
    private final By linkedinLink = By.cssSelector(".social_linkedin a");
    private final By footerCopy = By.className("footer_copy");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    private String toSlug(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }

    public void waitUntilLoaded() {
        WaitUtils.waitForVisibility(driver, inventoryContainer);
    }

    public boolean isInventoryDisplayed() {
        return isElementDisplayed(inventoryContainer);
    }

    public int getProductsCount() {
        return getCount(inventoryItems);
    }

    public boolean isLoadedWithProducts(int expectedCount) {
        return isInventoryDisplayed() && getProductsCount() == expectedCount;
    }

    public boolean isCartBadgeDisplayed() {
        return isElementDisplayedQuickly(cartBadge);
    }

    public int getCartBadgeCount() {
        if (!isCartBadgeDisplayed()) {
            return 0;
        }
        return Integer.parseInt(getText(cartBadge).trim());
    }

    public void addProductToCartByName(String productName) {
        click(By.id("add-to-cart-" + toSlug(productName)));
    }

    public void removeProductFromCartByName(String productName) {
        click(By.id("remove-" + toSlug(productName)));
    }

    public void openProductDetailsByTitle(String productName) {
        for (WebElement title : findAll(itemNames)) {
            if (title.getText().trim().equals(productName)) {
                highlight(title);
                title.click();
                return;
            }
        }
        throw new RuntimeException("Product title not found: " + productName);
    }

    public void clickProductImageByIndex(int index) {
        WebElement image = findAll(itemImages).get(index);
        highlight(image);
        image.click();
    }

    public void openCart() {
        click(cartLink);
    }

    public void addProductAndOpenCart(String productName) {
        addProductToCartByName(productName);
        openCart();
    }

    public String getDetailsProductTitle() {
        return getText(detailsTitle).trim();
    }

    public String getDetailsProductPrice() {
        return getText(detailsPrice).trim();
    }

    public void clickDetailsAddToCart() {
        click(detailsAddToCartBtn);
    }

    public boolean isDetailsRemoveButtonDisplayed() {
        return isElementDisplayed(detailsRemoveBtn);
    }

    public void sortByVisibleText(String visibleText) {
        Select select = new Select(find(sortDropdown));
        select.selectByVisibleText(visibleText);
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement el : findAll(itemNames)) {
            names.add(el.getText().trim());
        }
        return names;
    }

    public List<Double> getProductPricesAsDouble() {
        List<Double> prices = new ArrayList<>();
        for (WebElement el : findAll(itemPrices)) {
            String raw = el.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(raw));
        }
        return prices;
    }

    public List<String> getProductPriceTexts() {
        List<String> texts = new ArrayList<>();
        for (WebElement el : findAll(itemPrices)) {
            texts.add(el.getText().trim());
        }
        return texts;
    }

    public List<String> getProductImageSrcs() {
        List<String> srcs = new ArrayList<>();
        for (WebElement img : findAll(itemImages)) {
            srcs.add(img.getAttribute("src"));
        }
        return srcs;
    }

    public void openSidebarMenu() {
        click(burgerMenuButton);
    }

    public void closeSidebarMenu() {
        click(closeMenuButton);
    }

    public boolean isSidebarHidden() {
        String ariaHidden = getAttribute(menuWrap, "aria-hidden");
        return "true".equals(ariaHidden) || !isElementDisplayed(menuWrap);
    }

    public void clickResetAppState() {
        click(resetAppLink);
    }

    public void clickLogout() {
        click(logoutLink);
    }

    public void clickAbout() {
        click(aboutLink);
    }

    public boolean isFooterDisplayed() {
        return isElementDisplayed(footer);
    }

    public boolean areSocialIconsDisplayed() {
        return isElementDisplayed(twitterLink)
                && isElementDisplayed(facebookLink)
                && isElementDisplayed(linkedinLink);
    }

    public String getFooterCopyrightText() {
        return getText(footerCopy).trim();
    }

    public void assertInventoryLoaded(String message) {
        Assert.assertTrue(isLoadedWithProducts(TestConstants.EXPECTED_PRODUCTS_COUNT), message);
    }

    public void assertProductsSortedBy(String sortOption, String tcId) {
        String message = "Sorting mismatch in " + tcId;

        switch (sortOption) {
            case "Name (A to Z)":
                GeneralAssertions.assertSorted(getProductNames(), false, message);
                break;
            case "Name (Z to A)":
                GeneralAssertions.assertSorted(getProductNames(), true, message);
                break;
            case "Price (low to high)":
                GeneralAssertions.assertSorted(getProductPricesAsDouble(), false, message);
                break;
            case "Price (high to low)":
                GeneralAssertions.assertSorted(getProductPricesAsDouble(), true, message);
                break;
            default:
                Assert.fail("Unsupported sort option: " + sortOption);
        }
    }

    public void assertPricesFormat() {
        List<String> prices = getProductPriceTexts();
        Assert.assertFalse(prices.isEmpty());
        for (String price : prices) {
            Assert.assertTrue(price.matches("\\$\\d+\\.\\d{2}"), "Invalid price format: " + price);
        }
    }

    public void assertProductImagesLoaded() {
        List<String> srcs = getProductImageSrcs();

        Assert.assertEquals(srcs.size(), TestConstants.EXPECTED_PRODUCTS_COUNT, "Product images count mismatch");

        for (String src : srcs) {
            Assert.assertNotNull(src, "Image src is null");
            Assert.assertFalse(src.isBlank(), "Image src is blank");
            Assert.assertFalse(src.contains("404"), "Product image is broken/404: " + src);
        }
    }

    public void assertCartBadgeCount(int expectedCount) {
        Assert.assertEquals(getCartBadgeCount(), expectedCount);
    }

    public void assertProductDetailsPageOpened() {
        GeneralAssertions.assertUrlContains(getCurrentUrl(), TestConstants.INVENTORY_ITEM_URL_PART);
    }

    public void assertDetailsRemoveButtonDisplayed() {
        Assert.assertTrue(isDetailsRemoveButtonDisplayed());
    }

    public void assertSidebarOpen() {
        Assert.assertFalse(isSidebarHidden());
    }

    public void assertSidebarClosed() {
        Assert.assertTrue(isSidebarHidden());
    }

    public void assertOnLoginPage() {
        GeneralAssertions.assertUrlEquals(getCurrentUrl(), TestConstants.BASE_URL);
    }

    public void assertNotOnInventoryPage() {
        GeneralAssertions.assertUrlNotEquals(getCurrentUrl(), TestConstants.INVENTORY_URL);
    }

    public void assertAboutPageOpened() {
        GeneralAssertions.assertUrlContains(getCurrentUrl(), TestConstants.ABOUT_URL_PART);
    }

    public void assertFooterDisplayed() {
        Assert.assertTrue(isFooterDisplayed());
    }

    public void assertSocialIconsDisplayed() {
        Assert.assertTrue(areSocialIconsDisplayed());
    }

    public void assertFooterCopyright() {
        Assert.assertEquals(getFooterCopyrightText(), TestConstants.EXPECTED_FOOTER_COPYRIGHT);
    }
}