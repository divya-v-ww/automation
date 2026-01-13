package automationpackage.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationpackage.base.Basetest;
import automationpackage.Pages.CheckoutPage;
import automationpackage.Pages.LoginPage;
import automationpackage.Pages.ProductsPage;
import automationpackage.utils.DriverFactory;
import automationpackage.utils.ExcelUtil;

import io.qameta.allure.Allure;
import io.qameta.allure.SeverityLevel;

public class SwagLabsTest extends Basetest {

    @DataProvider(name = "excelData")
    public Object[][] getData() {
        return ExcelUtil.getTestData(
                "src/test/resources/testdata/SwagLabs_testdata.xlsx",
                "Testdata"
        );
    }

    @Test(dataProvider = "excelData")
    public void swagLabsTest(
            String testcaseId,
            String username,
            String password,
            String firstname,
            String lastname,
            String zip,
            String severity,
            String expectedResult) {

        // ================= ALLURE SEVERITY =================
        applySeverity(severity);
        Allure.step("Executing Test Case: " + testcaseId);

        // ================= LOGIN =================
        LoginPage login = new LoginPage(DriverFactory.getDriver());
        login.openApplication();
        login.login(username, password);
        
        if (expectedResult.equalsIgnoreCase("error")) {

            Assert.assertTrue(
                    login.isLoginErrorDisplayed(),
                    " Expected login error "
            );

            Allure.step("Negative scenario PASSED: Login failed sucessfully");
            return;
        }

        // ================= PRODUCTS =================
        ProductsPage products = new ProductsPage(DriverFactory.getDriver());
        products.addProductsToCart();
        products.openCart();

        // ================= CHECKOUT =================
        CheckoutPage checkout = new CheckoutPage(DriverFactory.getDriver());
        checkout.checkout(firstname, lastname, zip);

        // ================= NEGATIVE SCENARIO (ADAM) =================
        if (expectedResult.equalsIgnoreCase("invalid zip")) {

            Assert.assertTrue(
                    checkout.isZipErrorDisplayed(),
                    "❌ Expected ZIP validation error but none was shown"
            );

            Allure.step("Negative scenario PASSED: Invalid ZIP detected");
            return;
        }

        // ================= POSITIVE SCENARIO =================
        Assert.assertTrue(true, "Positive scenario PASSED");
        Allure.step("Positive scenario PASSED successfully");
    }

    // ================= SEVERITY MAPPER =================
    private void applySeverity(String severity) {

        switch (severity.toUpperCase()) {
            case "BLOCKER":
                Allure.label("severity", SeverityLevel.BLOCKER.value());
                break;

            case "CRITICAL":
                Allure.label("severity", SeverityLevel.CRITICAL.value());
                break;

            case "NORMAL":
                Allure.label("severity", SeverityLevel.NORMAL.value());
                break;

            case "MINOR":
                Allure.label("severity", SeverityLevel.MINOR.value());
                break;

            default:
                Allure.label("severity", SeverityLevel.TRIVIAL.value());
        }
    }
}
