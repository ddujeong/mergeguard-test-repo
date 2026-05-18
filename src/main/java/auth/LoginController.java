package auth;

public class LoginController {

    private AuthService authService =
            new AuthService();

    public void login() {

        authService.login(
            "test",
            "1234"
        );
    }
}
