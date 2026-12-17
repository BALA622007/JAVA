class LoginSecurity {
    static final int MAX_ATTEMPTS;

    static {
        MAX_ATTEMPTS = 3;
        System.out.println("Security policy loaded. Maximum attempts: " + MAX_ATTEMPTS);
    }

    static boolean eligibleForLogin(User user) {
        return !user.isLocked();
    }
}

class User {
    private final String username;
    private int loginAttempts;
    private boolean locked;

    User(String username) {
        this.username = username;
        this.loginAttempts = 0;
        this.locked = false;
    }

    void login(boolean correctPassword) {
        if (!LoginSecurity.eligibleForLogin(this)) {
            System.out.println(username + ": Account is locked.");
            return;
        }

        if (correctPassword) {
            loginAttempts = 0;
            System.out.println(username + ": Login successful.");
        } else {
            loginAttempts++;
            System.out.println(username + ": Incorrect password. Attempts: " + loginAttempts);
            if (loginAttempts >= LoginSecurity.MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + ": Account locked.");
            }
        }
    }

    boolean isLocked() {
        return locked;
    }

    void display() {
        System.out.println("Username: " + username + " | Attempts: " + loginAttempts
                + " | Locked: " + locked);
    }
}

public class Q09_LoginSecurityManagement {
    public static void main(String[] args) {
        User u1 = new User("arun");
        User u2 = new User("priya");
        User u3 = new User("kavin");

        u1.login(true);

        u2.login(false);
        u2.login(false);
        u2.login(true);

        u3.login(false);
        u3.login(false);
        u3.login(false);
        u3.login(true);

        u1.display();
        u2.display();
        u3.display();

        System.out.println("Can arun login? " + LoginSecurity.eligibleForLogin(u1));
        System.out.println("Can kavin login? " + LoginSecurity.eligibleForLogin(u3));
    }
}
