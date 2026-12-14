
package com.atlas.tests.patch;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;

import io.restassured.response.Response;

public class PartialUpdateUserTests extends BaseApiTest {

    @Test(description = "Verify partial user update using PATCH")
    public void verifyPartialUpdateUser() {

        logger.info("Starting PATCH user update test");

        Map<String, String> requestBody =
                Map.of("name", "Atlas Updated User");

        Response response =
                ApiClient.patch("/users/1", requestBody);

        Assert.assertEquals(response.statusCode(), 200,
                "Expected HTTP status 200");

        Assert.assertEquals(
                response.jsonPath().getInt("id"), 1,
                "User ID mismatch");

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                "Atlas Updated User",
                "Updated name mismatch");

        logger.info("PATCH user update test passed");
    }
}
