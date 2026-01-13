package automationpackage.utils;

import io.qameta.allure.Allure;

public class TestLogCollector {

    public static void logStep(String message) {
        Allure.step(message);
    }
}
