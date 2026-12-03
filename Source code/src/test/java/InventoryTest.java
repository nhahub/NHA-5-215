import dataProviders.InventoryDataProvider;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;
import utils.TestConstants;

public class InventoryTest extends LoggedInBaseTest {

    @Test(priority = 1,
            description = "TC_INV_001 - Verify Inventory page layout is displayed correctly and contains 6 products")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyInventoryLayoutAndProductsCount() {
        inventoryPage.assertInventoryLoaded("Inventory page or product count mismatch");
    }

    @Test(priority = 2,
            description = "TC_INV_002 - Verify user can add Sauce Labs Backpack to cart and cart badge updates to 1")
    @Severity(SeverityLevel.CRITICAL)
    public void addBackpackToCart() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.assertCartBadgeCount(1);
    }

    @Test(priority = 3,
            description = "TC_INV_003 - Verify user can remove Sauce Labs Backpack from cart and cart badge becomes 0")
    @Severity(SeverityLevel.NORMAL)
    public void removeBackpackFromCart() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.assertCartBadgeCount(1);

        inventoryPage.removeProductFromCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.assertCartBadgeCount(0);
    }

    @Test(priority = 4,
            dataProvider = "sortOptions",
            dataProviderClass = InventoryDataProvider.class,
            description = "TC_INV_004 / 046 / 005 / 047 - Verify product sorting options")
    @Severity(SeverityLevel.NORMAL)
    public void verifyProductSorting(String tcId, String sortOption) {
        inventoryPage.sortByVisibleText(sortOption);
        inventoryPage.assertProductsSortedBy(sortOption, tcId);
    }

    @Test(priority = 5,
            description = "TC_INV_006 - Verify clicking a product title opens the product details page")
    @Severity(SeverityLevel.NORMAL)
    public void openProductDetailsByTitle() {
        inventoryPage.openProductDetailsByTitle(TestConstants.BACKPACK_NAME);
        inventoryPage.assertProductDetailsPageOpened();
    }

    @Test(priority = 6,
            description = "TC_INV_007 - Verify clicking a product image opens the product details page")
    @Severity(SeverityLevel.MINOR)
    public void openProductDetailsByImage() {
        inventoryPage.clickProductImageByIndex(0);
        inventoryPage.assertProductDetailsPageOpened();
    }

    @Test(priority = 7,
            description = "TC_INV_008 - Verify clicking the cart icon navigates to the cart page")
    @Severity(SeverityLevel.CRITICAL)
    public void navigateToCartPage() {
        inventoryPage.openCart();
        cartPage.assertCartPageOpened();
    }

    @Test(priority = 8,
            description = "TC_INV_038 - Verify cart items remain in the cart after browser refresh")
    @Severity(SeverityLevel.NORMAL)
    public void cartItemsPersistAfterRefresh() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.refreshPage();
        inventoryPage.assertCartBadgeCount(1);
    }

    @Test(priority = 9,
            description = "TC_INV_039 - Verify all product prices are displayed in valid dollar currency format ($X.XX)")
    @Severity(SeverityLevel.MINOR)
    public void verifyPriceFormat() {
        inventoryPage.assertPricesFormat();
    }

    @Test(priority = 10,
            description = "TC_INV_040 - Verify adding multiple products updates the cart badge count correctly")
    @Severity(SeverityLevel.NORMAL)
    public void addMultipleProductsUpdatesBadge() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.addProductToCartByName(TestConstants.BIKE_LIGHT_NAME);
        inventoryPage.assertCartBadgeCount(2);
    }

    @Test(priority = 11,
            description = "TC_INV_009 - Verify the sidebar menu can be opened and closed successfully")
    @Severity(SeverityLevel.NORMAL)
    public void openAndCloseSidebarMenu() {
        inventoryPage.openSidebarMenu();
        inventoryPage.assertSidebarOpen();

        inventoryPage.closeSidebarMenu();
        inventoryPage.assertSidebarClosed();
    }

    @Test(priority = 12,
            description = "TC_INV_010 - Verify Reset App State clears all items from the cart")
    @Severity(SeverityLevel.NORMAL)
    public void resetAppStateClearsCart() {
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.assertCartBadgeCount(1);

        inventoryPage.openSidebarMenu();
        inventoryPage.clickResetAppState();
        inventoryPage.assertCartBadgeCount(0);
    }

    @Test(priority = 13,
            description = "TC_INV_041 - Verify logout redirects user to the login page and browser Back button cannot restore the session")
    @Severity(SeverityLevel.CRITICAL)
    public void logoutAndPreventBackNavigation() {
        inventoryPage.openSidebarMenu();
        inventoryPage.clickLogout();
        inventoryPage.assertOnLoginPage();

        inventoryPage.goBack();
        inventoryPage.assertNotOnInventoryPage();
    }

    @Test(priority = 14,
            description = "TC_INV_042 - Verify the About sidebar link redirects to Sauce Labs website")
    @Severity(SeverityLevel.MINOR)
    public void aboutLinkRedirectsToSauceLabs() {
        inventoryPage.openSidebarMenu();
        inventoryPage.clickAbout();
        inventoryPage.assertAboutPageOpened();
    }

    @Test(priority = 15,
            description = "TC_INV_105 - Verify footer section is displayed on the Inventory page")
    @Severity(SeverityLevel.MINOR)
    public void verifyFooterDisplayed() {
        inventoryPage.assertFooterDisplayed();
    }

    @Test(priority = 16,
            description = "TC_INV_107 - Verify Twitter/X, Facebook, and LinkedIn social media icons are displayed in the footer")
    @Severity(SeverityLevel.MINOR)
    public void verifySocialMediaIconsInFooter() {
        inventoryPage.assertSocialIconsDisplayed();
    }

    @Test(priority = 17,
            description = "TC_INV_112 - Verify footer copyright text matches the expected text")
    @Severity(SeverityLevel.MINOR)
    public void verifyFooterCopyrightText() {
        inventoryPage.assertFooterCopyright();
    }

    @Test(priority = 18,
            description = "TC_INV_042 (Problem User) - Verify sidebar menu opens and closes correctly for problem_user")
    @Severity(SeverityLevel.NORMAL)
    public void sidebarForProblemUser() {
        loginAs(TestConstants.PROBLEM_USER, TestConstants.VALID_PASS);
        inventoryPage.openSidebarMenu();
        inventoryPage.assertSidebarOpen();

        inventoryPage.closeSidebarMenu();
        inventoryPage.assertSidebarClosed();
    }

    @Test(priority = 19,
            description = "TC_INV_023 - Verify product images for problem_user")
    @Severity(SeverityLevel.NORMAL)
    public void verifyProductImagesForProblemUser() {
        loginAs(TestConstants.PROBLEM_USER, TestConstants.VALID_PASS);
        inventoryPage.assertProductImagesLoaded();
    }

    @Test(priority = 20,
            description = "TC_INV_043 - Verify Inventory page loads for performance_glitch_user")
    @Severity(SeverityLevel.NORMAL)
    public void verifyInventoryLoadsForPerformanceGlitchUser() {
        loginAs(TestConstants.PERFORMANCE_USER, TestConstants.VALID_PASS);
        inventoryPage.assertInventoryLoaded("Failed to load Inventory for performance_glitch_user");
    }

    @Test(priority = 21,
            dataProvider = "multiUserInventoryChecks",
            dataProviderClass = InventoryDataProvider.class,
            description = "TC_INV_063 & TC_INV_102 - Verify Inventory page loads and displays 6 products for error_user and visual_user")
    @Severity(SeverityLevel.NORMAL)
    public void verifyInventoryForSpecialUsers(String tcId, String username) {
        loginAs(username, TestConstants.VALID_PASS);
        inventoryPage.assertInventoryLoaded("Failed in " + tcId);
    }

    @Test(priority = 22,
            description = "TC_INV_018 - Verify Inventory page layout in mobile viewport (375x667)")
    @Severity(SeverityLevel.NORMAL)
    public void verifyMobileViewport375x667() {
        inventoryPage.setViewportSize(375, 667);
        inventoryPage.assertInventoryLoaded("Failed in mobile viewport 375x667");
    }

    @Test(priority = 23,
            description = "TC_INV_038 (Problem User) - Verify cart items persist after page refresh for problem_user")
    @Severity(SeverityLevel.NORMAL)
    public void verifyCartPersistAfterRefreshForProblemUser() {
        loginAs(TestConstants.PROBLEM_USER, TestConstants.VALID_PASS);
        inventoryPage.addProductToCartByName(TestConstants.BACKPACK_NAME);
        inventoryPage.refreshPage();
        inventoryPage.assertCartBadgeCount(1);
    }

    @Test(priority = 24,
            description = "TC_INV_102 - Verify mobile layout displays correctly for visual_user with all products visible")
    @Severity(SeverityLevel.NORMAL)
    public void verifyMobileLayoutForVisualUser() {
        inventoryPage.setViewportSize(375, 667);
        loginAs(TestConstants.VISUAL_USER, TestConstants.VALID_PASS);
        inventoryPage.assertInventoryLoaded("Failed in mobile layout for visual_user");
    }
}