
package com.atlas.tests.get;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;

import io.restassured.response.Response;

public class GetUserTests extends BaseApiTest {

    @Test(description = "Verify successful retrieval of an existing user")
    public void verifyGetUser() {

        logger.info("Starting GET user test");

        Response response = ApiClient.get("/users/1");

        logger.info("GET response status: {}", response.statusCode());

        Assert.assertEquals(response.statusCode(), 200,
                "Expected HTTP status 200");

        Assert.assertEquals(response.jsonPath().getInt("id"), 1,
                "User ID mismatch");

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                "Leanne Graham",
                "User name mismatch");

        Assert.assertEquals(
                response.jsonPath().getString("email"),
                "Sincere@april.biz",
                "User email mismatch");

        Assert.assertTrue(
                response.contentType().toLowerCase().contains("application/json"),
                "Response content type should be JSON");

        long responseTime = response.time();

        Assert.assertTrue(
                responseTime <= 5000,
                "Response time exceeded 5000 ms. Actual: " + responseTime);

        logger.info("GET user test passed. Response time: {} ms",
                responseTime);
    }

    @Test(description = "Verify retrieval of a non-existing user")
    public void verifyGetNonExistingUser() {

        logger.info("Starting GET non-existing user test");

        Response response = ApiClient.get("/users/9999");

        Assert.assertEquals(response.statusCode(), 404,
                "Expected HTTP status 404");

        logger.info("Non-existing user test passed");
    }
}
