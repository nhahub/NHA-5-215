import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.GeneralAssertions;

public class CheckoutPage extends BasePage {

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    private final By productName = By.className("inventory_item_name");
    private final By productPrice = By.className("inventory_item_price");
    private final By quantity = By.className("cart_quantity");
    private final By itemTotal = By.className("summary_subtotal_label");
    private final By tax = By.className("summary_tax_label");
    private final By total = By.className("summary_total_label");
    private final By finishButton = By.id("finish");

    private final By successMessage = By.className("complete-header");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillCustomerInformation(
            String firstName,
            String lastName,
            String postalCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getQuantity() {
        return getText(quantity);
    }

    public double getItemTotalValue() {

        return Double.parseDouble(
                getText(itemTotal)
                        .replace("Item total: $", "")
                        .trim());
    }

    public double getTaxValue() {
        return Double.parseDouble(
                getText(tax)
                        .replace("Tax: $", "")
                        .trim());
    }

    public double getTotalValue() {
        return Double.parseDouble(
                getText(total)
                        .replace("Total: $", "")
                        .trim());
    }


    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public boolean isBackHomeDisplayed() {
        return isElementDisplayed(backHomeButton);
    }

    public void assertProductName(String expectedName) {
        Assert.assertEquals(getProductName(), expectedName);
    }

    public void assertProductPrice(String expectedPrice) {
        Assert.assertEquals(getProductPrice(), expectedPrice);
    }

    public void assertQuantity(String expectedQuantity) {
        Assert.assertEquals(getQuantity(), expectedQuantity);
    }

    public void assertItemTotal(double expectedItemTotal) {
        GeneralAssertions.assertAmountEquals(getItemTotalValue(), expectedItemTotal);
    }

    public void assertTotalEqualsItemTotalPlusTax() {
        double expectedTotal = getItemTotalValue() + getTaxValue();
        GeneralAssertions.assertAmountEquals(getTotalValue(), expectedTotal);
    }

    public void assertErrorMessage(String expectedMessage) {
        Assert.assertEquals(getErrorMessage(), expectedMessage);
    }

    public void assertSuccessMessage(String expectedMessage) {
        Assert.assertEquals(getSuccessMessage(), expectedMessage);
    }

    public void assertBackHomeButtonDisplayed() {
        Assert.assertTrue(isBackHomeDisplayed());
    }
}