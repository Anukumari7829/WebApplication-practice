package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    WebDriver driver;

    By product = By.xpath("(//div[@class='inventory_item'])[1]");
    By addToCart = By.id("add-to-cart-sauce-labs-backpack");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectProduct() {
        driver.findElement(product).click();
    }

    public void clickAddToCart() {
        driver.findElement(addToCart).click();
    }
}
