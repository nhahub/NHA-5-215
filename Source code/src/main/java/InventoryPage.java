import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    //Header&Menu Locators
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

    //Products Locators
    private final By inventoryItems = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By itemImages = By.cssSelector(".inventory_item_img img");

    //Locators - Product Details View
    private final By detailsTitle = By.className("inventory_details_name");
    private final By detailsPrice = By.className("inventory_details_price");
    private final By detailsAddToCartBtn = By.cssSelector("button[id^='add-to-cart']");
    private final By detailsRemoveBtn = By.cssSelector("button[id^='remove']");

    //Locators - Footer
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

    public boolean isInventoryDisplayed() {
        return isElementDisplayed(inventoryContainer);
    }

    public int getProductsCount() {
        return getCount(inventoryItems);
    }

    public boolean isCartBadgeDisplayed() {
        return isElementDisplayed(cartBadge);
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
}