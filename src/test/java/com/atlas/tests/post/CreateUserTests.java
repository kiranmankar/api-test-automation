
package com.atlas.tests.post;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;
import com.atlas.utils.TestDataReader;
import com.fasterxml.jackson.databind.JsonNode;

import io.restassured.response.Response;

public class CreateUserTests extends BaseApiTest {

    @Test(description = "Verify successful creation of a user")
    public void verifyCreateUser() {

        logger.info("Starting POST create user test");

        JsonNode userData =
                TestDataReader.readJson("users.json").path("validUser");

        Response response = ApiClient.post("/users", userData);

        logger.info("POST response status: {}", response.statusCode());

        Assert.assertEquals(response.statusCode(), 201,
                "Expected HTTP status 201");

        Assert.assertEquals(
                response.jsonPath().getString("name"),
                userData.path("name").asText(),
                "Created user name mismatch");

        Assert.assertEquals(
                response.jsonPath().getString("username"),
                userData.path("username").asText(),
                "Created username mismatch");

        Assert.assertEquals(
                response.jsonPath().getString("email"),
                userData.path("email").asText(),
                "Created user email mismatch");

        Assert.assertTrue(
                response.jsonPath().getInt("id") > 0,
                "Response should contain a generated user ID");

        Assert.assertTrue(
                response.contentType().toLowerCase().contains("application/json"),
                "Response content type should be JSON");

        logger.info("POST create user test passed. Simulated ID: {}",
                response.jsonPath().getInt("id"));
    }
}
