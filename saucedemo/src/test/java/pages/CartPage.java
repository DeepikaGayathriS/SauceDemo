package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By cartIcon = By.className("shopping_cart_link");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }

    public void checkout() {
        driver.findElement(checkoutButton).click();
    }

    public boolean isItemInCart(String itemName) {
        return driver.findElements(By.xpath("//div[text()='" + itemName + "']")).size() > 0;
    }

    public void removeItemFromCart(String itemName) {
        driver.findElement(By.xpath("//div[text()='" + itemName + "']/ancestor::div[@class='cart_item']//button")).click();
    }

    public void clickContinueShopping() {
        driver.findElement(By.id("continue-shopping")).click();
    }
}
