package automationpackage.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import automationpackage.utils.DriverFactory;

public class Basetest {

    @BeforeMethod
    public void setup() {
        DriverFactory.initDriver();
        
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}

