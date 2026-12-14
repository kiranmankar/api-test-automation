
package com.atlas.tests.put;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;
import com.atlas.utils.TestDataReader;

import com.fasterxml.jackson.databind.JsonNode;

import io.restassured.response.Response;

public class UpdateUserTests extends BaseApiTest {

    @Test(description = "Verify complete user update using PUT")
    public void verifyUpdateUser() {

        logger.info("Starting PUT user update test");

        JsonNode userData =
                TestDataReader.readJson("users.json").path("validUser");

        Response response = ApiClient.put("/users/1", userData);

        Assert.assertEquals(response.statusCode(), 200,
                "Expected HTTP status 200");

        Assert.assertEquals(
                response.jsonPath().getInt("id"), 1,
                "User ID mismatch");

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                userData.path("name").asText(),
                "Updated name mismatch");

        Assert.assertEquals(
                response.jsonPath().getString("email"),
                userData.path("email").asText(),
                "Updated email mismatch");

        logger.info("PUT user update test passed");
    }
}
