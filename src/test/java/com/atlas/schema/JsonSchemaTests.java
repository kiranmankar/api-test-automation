
package com.atlas.schema;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.atlas.clients.ApiClient;
import com.atlas.tests.base.BaseApiTest;

import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class JsonSchemaTests extends BaseApiTest {

    @Test(description = "Validate GET user response against JSON schema")
    public void verifyUserResponseSchema() {

        logger.info("Starting JSON schema validation test");

        Response response = ApiClient.get("/users/1");

        Assert.assertEquals(response.statusCode(), 200,
                "Expected HTTP 200 before schema validation");

        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));

        logger.info("User response JSON schema validation passed");
    }
}
