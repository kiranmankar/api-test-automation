
package com.atlas.tests.delete;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;

import io.restassured.response.Response;

public class DeleteUserTests extends BaseApiTest {

    @Test(description = "Verify user deletion using DELETE")
    public void verifyDeleteUser() {

        logger.info("Starting DELETE user test");

        Response response = ApiClient.delete("/users/1");

        Assert.assertEquals(response.statusCode(), 200,
                "Expected HTTP status 200");

        logger.info("DELETE response status: {}",
                response.statusCode());

        logger.info("DELETE user test passed");
    }
}
