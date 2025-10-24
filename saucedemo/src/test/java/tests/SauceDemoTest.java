package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.*;
import java.util.HashMap;
import java.util.Map;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class SauceDemoTest {
    WebDriver driver;
    LoginPage loginPage;
    InventoryPage inventoryPage;
    CartPage cartPage;
    CheckoutPage checkoutPage;

    @BeforeEach
    void setup() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-features=PasswordLeakDetection");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    @Order(1)
    @DisplayName("Test to sort product and checkout")
    void testSortAndCheckout() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage = new InventoryPage(driver);
        inventoryPage.sortBy("Price (low to high)");
        inventoryPage.addLowestPricedProductToCart();

        cartPage = new CartPage(driver);
        cartPage.goToCart();
        cartPage.checkout();

        checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillInfo("John", "Doe", "12345");
        checkoutPage.finishCheckout();//
        Assertions.assertTrue(checkoutPage.getConfirmationMessage().contains("Thank you"));
    }

    @Test
    @Order(2)
    @DisplayName("Test to add and remove product from cart")
    void testAddAndRemoveFromCart() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCartByName("Sauce Labs Backpack");

        cartPage = new CartPage(driver);
        cartPage.goToCart();

        // Verify the item is in the cart
        Assertions.assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"),
                "Item was not added to the cart!");

        // Remove the item
        cartPage.removeItemFromCart("Sauce Labs Backpack");

        // Verify it’s no longer in the cart
        Assertions.assertFalse(cartPage.isItemInCart("Sauce Labs Backpack"),
                "Item was not removed from the cart!");
    }

    @Test
    @Order(3)
    @DisplayName("Test with Locked-Out User")
    void testLockedOutUser() {
        loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        // Assert that an error message is displayed
        String errorMsg = loginPage.getErrorMessage();
        Assertions.assertTrue(errorMsg.contains("Sorry, this user has been locked out."),
                "Expected login error message was not displayed!");
    }

    @Test
    @Order(4)
    @DisplayName("Test with Invalid Login Credentials")
    void testInvalidLogin() {
        loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", "wrong_password");

        // Assert that an error message is displayed
        String errorMsg = loginPage.getErrorMessage();
        Assertions.assertTrue(errorMsg.contains("Username and password do not match"),
                "Expected login error message was not displayed!");
    }

    @Test
    @Order(5)
    @DisplayName("Continue Shopping")
    void testContinueShoppingButton() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCartByName("Sauce Labs Backpack");

        cartPage = new CartPage(driver);
        cartPage.goToCart();
        cartPage.clickContinueShopping();

        Assertions.assertTrue(inventoryPage.isOnInventoryPage(),
                "Continue Shopping button did not navigate back to inventory page!");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
