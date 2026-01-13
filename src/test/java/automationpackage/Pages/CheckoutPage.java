package automationpackage.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private WebDriver driver;

    // ===== Locators =====
    private By checkoutBtn = By.id("checkout");
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueBtn = By.id("continue");
    private By finishBtn = By.id("finish");

    // 🔴 Error message shown when zip is invalid
    private By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // ===== Checkout flow =====
    public void checkout(String fname, String lname, String zip) {
        driver.findElement(checkoutBtn).click();
        driver.findElement(firstName).sendKeys(fname);
        driver.findElement(lastName).sendKeys(lname);
        driver.findElement(postalCode).sendKeys(zip);
        driver.findElement(continueBtn).click();
    }

    // ===== NEGATIVE VALIDATION METHODS =====

    // ✔ Checks whether zip validation error is displayed
    public boolean isZipErrorDisplayed() {
        return driver.findElements(errorMessage).size() > 0;
    }

    // ✔ Returns the error message text
    public String getZipErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

    // ===== Finish checkout (POSITIVE ONLY) =====
    public void finishCheckout() {
        driver.findElement(finishBtn).click();
    }
}
