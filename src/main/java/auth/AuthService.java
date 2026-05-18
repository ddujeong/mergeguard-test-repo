package auth;

public class AuthService {

	public boolean login(String id, String password) {
	    validateInput(id, password);
	    return true;
	}

	private void validateInput(String id, String password) {
	}
}
