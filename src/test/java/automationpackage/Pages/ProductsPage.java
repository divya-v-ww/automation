package automationpackage.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ProductsPage {

    private WebDriver driver;
    private Actions actions;

    private By backpack = By.id("add-to-cart-sauce-labs-backpack");
    private By bikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private By cartIcon = By.className("shopping_cart_link");
    private By menu = By.id("react-burger-menu-btn");
    private By logout = By.id("logout_sidebar_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    private void actionsClick(By locator) {
        WebElement element = driver.findElement(locator);
        actions.moveToElement(element).click().perform();
    }

    public void addProductsToCart() {
        actionsClick(backpack);
        actionsClick(bikeLight);
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public void logout() {
        driver.findElement(menu).click();
        driver.findElement(logout).click();
    }
}
