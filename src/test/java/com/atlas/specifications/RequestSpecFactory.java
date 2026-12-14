
package com.atlas.specifications;

import com.atlas.authentication.TokenManager;
import com.atlas.config.ConfigManager;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecFactory {

    private RequestSpecFactory() {
        // Prevent object creation
    }

    public static RequestSpecification getRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getProperty("base.url"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new ErrorLoggingFilter())
                .build();
    }

    public static RequestSpecification
            getAuthenticatedRequestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getProperty("base.url"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader(
                        "Authorization",
                        "Bearer " + TokenManager.requireAccessToken())
                .addFilter(new ErrorLoggingFilter())
                .build();
    }
}
