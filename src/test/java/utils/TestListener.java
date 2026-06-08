package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.printf("=== STARTING TEST %s ===%n", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.printf("=== PASSED TEST %s ===%n", result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.printf("=== FAILED TEST %s ===%n", result.getName());

        AllureUtils.takeScreenshot();
    }
}