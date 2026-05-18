package auth;

public class AuthService {

    private JwtTokenProvider jwtTokenProvider = new JwtTokenProvider();

    public boolean login(String id, String password) {
        validateInput(id, password);
        checkBlockedUser(id);
        findUser(id);
        checkPassword(password);
        jwtTokenProvider.issueToken(id);

        return true;
    }

    private void validateInput(String id, String password) {
    }

    private void findUser(String id) {
    }

    private void checkPassword(String password) {
    }
    private void checkBlockedUser(String id) {
    }
}