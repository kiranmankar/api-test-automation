
package com.atlas.tests.boundary;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;

import io.restassured.response.Response;

public class BoundaryApiTests extends BaseApiTest {

    @Test(description = "Verify API response with zero limit")
    public void verifyZeroLimit() {

        logger.info("Starting zero limit boundary test");

        Response response = ApiClient.get("/users?_limit=0");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getList("$").size(), 0,
                "Expected empty user list for zero limit");

        logger.info("Zero limit boundary test passed");
    }

    @Test(description = "Verify API response with minimum limit")
    public void verifyMinimumLimit() {

        logger.info("Starting minimum limit boundary test");

        Response response = ApiClient.get("/users?_limit=1");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getList("$").size(), 1,
                "Expected one user");

        logger.info("Minimum limit boundary test passed");
    }

    @Test(description = "Verify API response with standard limit")
    public void verifyStandardLimit() {

        logger.info("Starting standard limit boundary test");

        Response response = ApiClient.get("/users?_limit=10");

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getList("$").size(), 10,
                "Expected ten users");

        logger.info("Standard limit boundary test passed");
    }
}
