
package com.atlas.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import io.qameta.allure.Allure;

import java.io.PrintWriter;
import java.io.StringWriter;

public class FrameworkTestListener implements ITestListener {

    private static final Logger logger =
            LogManager.getLogger(FrameworkTestListener.class);

    @Override
    public void onStart(ITestContext context) {
        logger.info("========================================");
        logger.info("TEST SUITE STARTED: {}", context.getName());
        logger.info("========================================");
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("========================================");
        logger.info("TEST SUITE FINISHED: {}", context.getName());
        logger.info("Passed: {}", context.getPassedTests().size());
        logger.info("Failed: {}", context.getFailedTests().size());
        logger.info("Skipped: {}", context.getSkippedTests().size());
        logger.info("========================================");
    }

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("STARTED: {}", getTestName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("PASSED: {}", getTestName(result));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("FAILED: {}", getTestName(result), result.getThrowable());

        if (result.getThrowable() != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);

            result.getThrowable().printStackTrace(printWriter);

            Allure.addAttachment(
                    "Failure Details",
                    "text/plain",
                    stringWriter.toString(),
                    ".txt"
            );
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("SKIPPED: {}", getTestName(result));

        if (result.getThrowable() != null) {
            Allure.addAttachment(
                    "Skip Reason",
                    "text/plain",
                    result.getThrowable().toString()
            );
        }
    }

    private String getTestName(ITestResult result) {
        return result.getTestClass().getName()
                + " :: "
                + result.getMethod().getMethodName();
    }
}
