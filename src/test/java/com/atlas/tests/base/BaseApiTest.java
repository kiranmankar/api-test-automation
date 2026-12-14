
package com.atlas.tests.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeClass;

import com.atlas.config.ConfigManager;

import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;

public abstract class BaseApiTest {

    protected static final Logger logger =
            LogManager.getLogger(BaseApiTest.class);

    @BeforeClass(alwaysRun = true)
    public void setUpApiFramework() {

        String baseUrl = ConfigManager.getProperty("base.url");

        RestAssured.baseURI = baseUrl;
        RestAssured.basePath = "";

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails(
                LogDetail.ALL);

        logger.info("========================================");
        logger.info("API Automation Framework Initialized");
        logger.info("Environment: {}",
                ConfigManager.getProperty("environment"));
        logger.info("Base URL: {}", baseUrl);
        logger.info("========================================");
    }
}
