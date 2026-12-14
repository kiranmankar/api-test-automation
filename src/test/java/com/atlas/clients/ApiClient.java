
package com.atlas.clients;

import static io.restassured.RestAssured.given;

import com.atlas.specifications.RequestSpecFactory;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {

    private ApiClient() {
        // Prevent object creation
    }

    private static RequestSpecification getSpecification(
            boolean authenticated) {

        return authenticated
                ? RequestSpecFactory.getAuthenticatedRequestSpec()
                : RequestSpecFactory.getRequestSpec();
    }

    // GET Request
    public static Response get(String endpoint) {
        return get(endpoint, false);
    }

    public static Response get(
            String endpoint, boolean authenticated) {

        return given()
                .spec(getSpecification(authenticated))
                .when()
                .get(endpoint);
    }

    // POST Request
    public static Response post(
            String endpoint, Object requestBody) {

        return post(endpoint, requestBody, false);
    }

    public static Response post(
            String endpoint,
            Object requestBody,
            boolean authenticated) {

        return given()
                .spec(getSpecification(authenticated))
                .body(requestBody)
                .when()
                .post(endpoint);
    }

    // PUT Request
    public static Response put(
            String endpoint, Object requestBody) {

        return put(endpoint, requestBody, false);
    }

    public static Response put(
            String endpoint,
            Object requestBody,
            boolean authenticated) {

        return given()
                .spec(getSpecification(authenticated))
                .body(requestBody)
                .when()
                .put(endpoint);
    }

    // PATCH Request
    public static Response patch(
            String endpoint, Object requestBody) {

        return patch(endpoint, requestBody, false);
    }

    public static Response patch(
            String endpoint,
            Object requestBody,
            boolean authenticated) {

        return given()
                .spec(getSpecification(authenticated))
                .body(requestBody)
                .when()
                .patch(endpoint);
    }

    // DELETE Request
    public static Response delete(String endpoint) {
        return delete(endpoint, false);
    }

    public static Response delete(
            String endpoint, boolean authenticated) {

        return given()
                .spec(getSpecification(authenticated))
                .when()
                .delete(endpoint);
    }
}
