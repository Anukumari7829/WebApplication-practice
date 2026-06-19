package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.*;
import pages.*;
import utils.DriverFactory;

public class EcommerceSteps {

    WebDriver driver = DriverFactory.getDriver();

    LoginPage loginPage = new LoginPage(driver);
    ProductsPage productsPage = new ProductsPage(driver);
    CartPage cartPage = new CartPage(driver);

    @Given("user is on login page")
    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    @When("user logs in with username {string} and password {string}")
    public void login(String user, String pass) {
        loginPage.login(user, pass);
    }

    @Then("user should be redirected to products page")
    public void verifyLogin() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @When("user selects a product")
    public void selectProduct() {
        productsPage.selectProduct();
    }

    @When("user clicks on add to cart")
    public void addToCart() {
        productsPage.clickAddToCart();
    }

    @Then("product should be added to cart")
    public void verifyCart() {
        cartPage.openCart();
        Assert.assertTrue(cartPage.isProductAdded());
    }
}
