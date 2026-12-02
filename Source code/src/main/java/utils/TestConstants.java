package utils;

public final class TestConstants {


    // Login ثوابت
    public static final String INVALID_CREDENTIALS_MSG =
            "Epic sadface: Username and password do not match any user in this service";
    public static final String LOCKED_OUT_MSG =
            "Epic sadface: Sorry, this user has been locked out.";
    public static final String EMPTY_FIELDS_MSG =
            "you must enter username and password";
    public static final String PASSWORD_INPUT_TYPE = "password";
    public static final String USERNAME_PLACEHOLDER = "Username";
    public static final String PASSWORD_PLACEHOLDER = "Password";

    // URLs & Users ثوابت
    public static final String BASE_URL = ConfigReader.get("base.url");
    public static final String INVENTORY_URL = ConfigReader.get("inventory.url");
    public static final String VALID_USER = ConfigReader.get("valid.username");
    public static final String VALID_PASS = ConfigReader.get("valid.password");
    public static final String PROBLEM_USER = ConfigReader.get("problem.username");
    public static final String ERROR_USER = ConfigReader.get("error.username");
    public static final String PERFORMANCE_USER = ConfigReader.get("performance.username");
    public static final String VISUAL_USER = ConfigReader.get("visual.username");

    // Navigation & Page URL parts ثوابت
    public static final String INVENTORY_ITEM_URL_PART = "inventory-item.html";
    public static final String CART_URL_PART = "cart.html";
    public static final String CHECKOUT_STEP_ONE_URL_PART = "checkout-step-one.html";

    // Inventory & Cart ثوابت
    public static final String BACKPACK_NAME = "Sauce Labs Backpack";
    public static final String BIKE_LIGHT_NAME = "Sauce Labs Bike Light";
    public static final String DEFAULT_ITEM_QUANTITY = "1";
    public static final int EXPECTED_PRODUCTS_COUNT = 6;
    public static final String ABOUT_URL_PART = "saucelabs.com";
    public static final String EXPECTED_FOOTER_COPYRIGHT =
            "© 2026 Sauce Labs. All Rights Reserved. Terms of Service | Privacy Policy";

    // Checkout ثوابت

    public static final String FIRST_NAME = "Mai";
    public static final String LAST_NAME = "Ramadan";
    public static final String POSTAL_CODE = "21500";
    public static final String BACKPACK_PRICE = "$29.99";
    public static final String BACKPACK_QUANTITY = "1";
    public static final String FIRST_NAME_REQUIRED_ERROR =
            "Error: First Name is required";
    public static final String ORDER_SUCCESS_MESSAGE =
            "Thank you for your order!";
}