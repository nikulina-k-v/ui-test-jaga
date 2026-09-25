package learn.qa.config;

import org.jspecify.annotations.NonNull;

public enum LocalConfig {
    INSTANCE;

    @NonNull
    public String frontUrl() {return "https://sso-dev.lukit.ru/auth/realms/jaga/protocol/openid-connect/auth?scope=openid&response_type=code&client_id=jaga&redirect_uri=https://dev4-jaga.lukit.ru/authenticator?appRedirectUrl=%252F"; }

    @NonNull
    public String baseUrl() {return "https://dev4-jaga.lukit.ru/"; }

    @NonNull
    public String backendUrl() {return "https://dev4-tasks.lukit.ru/backend/"; }
}
