package auth;

public class AuthService {

	public boolean login(String id, String password) {
	    validateInput(id, password);
	    findUser(id);
	    checkPassword(password);
	    issueToken(id);

	    return true;
	}

	private void validateInput(String id, String password) {
	}

	private void findUser(String id) {
	}

	private void checkPassword(String password) {
	}

	private void issueToken(String id) {
	}
}
