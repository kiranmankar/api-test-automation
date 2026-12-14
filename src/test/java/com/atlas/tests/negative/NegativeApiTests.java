
package com.atlas.tests.negative;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;

import io.restassured.response.Response;

public class NegativeApiTests extends BaseApiTest {

    @Test(description = "Verify response for a non-existent user")
    public void verifyNonExistentUser() {

        logger.info("Starting non-existent user test");

        Response response = ApiClient.get("/users/999999");

        Assert.assertEquals(response.statusCode(), 404,
                "Expected HTTP 404 for non-existent user");

        logger.info("Non-existent user test passed");
    }

    @Test(description = "Verify response for an invalid API endpoint")
    public void verifyInvalidEndpoint() {

        logger.info("Starting invalid endpoint test");

        Response response = ApiClient.get("/invalid-endpoint");

        Assert.assertEquals(response.statusCode(), 404,
                "Expected HTTP 404 for invalid endpoint");

        logger.info("Invalid endpoint test passed");
    }

    @Test(description = "Verify response for an invalid nested resource")
    public void verifyInvalidNestedResource() {

        logger.info("Starting invalid nested resource test");

        Response response = ApiClient.get("/users/1/invalid-resource");

        Assert.assertEquals(response.statusCode(), 404,
                "Expected HTTP 404 for invalid nested resource");

        logger.info("Invalid nested resource test passed");
    }
}
