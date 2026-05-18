package auth;

public class JwtTokenProvider {

    public String extractUserId(String token) {
        return "user";
    }

    public String issueToken(String userId) {
        return "token";
    }
}