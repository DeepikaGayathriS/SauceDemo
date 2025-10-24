package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    private By sortDropdown = By.className("product_sort_container");
    private By inventoryItems = By.className("inventory_item");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void sortBy(String sortOption) {
        driver.findElement(sortDropdown).sendKeys(sortOption);
    }

    public void addLowestPricedProductToCart() {
        List<WebElement> items = driver.findElements(inventoryItems);
        WebElement firstItem = items.get(0);
        firstItem.findElement(By.tagName("button")).click();
    }

    public void addProductToCartByName(String productName) {
        String xpath = "//div[contains(@class,'inventory_item_name') and text()='"+ productName +"']/following::button[1]";
        driver.findElement(By.xpath(xpath)).click();
    }

    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }
}
