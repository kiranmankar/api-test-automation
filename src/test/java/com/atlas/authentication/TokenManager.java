
package com.atlas.authentication;

import java.util.Optional;

public final class TokenManager {

    private static final String TOKEN_PROPERTY = "api.auth.token";
    private static final String TOKEN_ENVIRONMENT_VARIABLE =
            "API_AUTH_TOKEN";

    private TokenManager() {
        // Prevent object creation
    }

    public static Optional<String> getAccessToken() {

        String token = System.getProperty(TOKEN_PROPERTY);

        if (token == null || token.isBlank()) {
            token = System.getenv(TOKEN_ENVIRONMENT_VARIABLE);
        }

        if (token == null || token.isBlank()) {
            return Optional.empty();
        }

        return Optional.of(token.trim());
    }

    public static String requireAccessToken() {

        return getAccessToken()
                .orElseThrow(() -> new IllegalStateException(
                        "Authentication token is missing. "
                        + "Set -Dapi.auth.token or API_AUTH_TOKEN."));
    }

    public static boolean isTokenAvailable() {
        return getAccessToken().isPresent();
    }
}
