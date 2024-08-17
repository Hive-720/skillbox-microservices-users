package autum.com.users.api.util;

import org.springframework.security.oauth2.jwt.Jwt;

public abstract class JwtUtil {

    public static final String USER = "USERS_VIEWER";
    public static final String ADMIN = "USERS_ADMIN";

    private static final String LOGIN = "preferred_username";
    private static final String EMAIL = "email";

    public static String getLogin(Jwt jwt) {
        return (String) jwt.getClaims().get(LOGIN);
    }

    public static String getEmail(Jwt jwt) {
        return (String) jwt.getClaims().get(EMAIL);
    }
}