package dataProviders;

import org.testng.annotations.DataProvider;
import utils.TestConstants;

public class InventoryDataProvider {

    @DataProvider(name = "sortOptions")
    public static Object[][] sortOptions() {
        return new Object[][]{
                {"TC_INV_004", "Name (A to Z)"},
                {"TC_INV_046", "Name (Z to A)"},
                {"TC_INV_005", "Price (low to high)"},
                {"TC_INV_047", "Price (high to low)"}
        };
    }

    @DataProvider(name = "multiUserInventoryChecks")
    public static Object[][] multiUserInventoryChecks() {
        return new Object[][]{
                {"TC_INV_063", TestConstants.ERROR_USER},
                {"TC_INV_102", TestConstants.VISUAL_USER}
        };
    }
}