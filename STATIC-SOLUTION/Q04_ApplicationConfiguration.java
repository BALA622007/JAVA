class AppConfig {
    static final String APP_NAME;
    static final String VERSION;
    static final int MAX_USER_SESSIONS;

    static {
        APP_NAME = "Campus Portal";
        VERSION = "2.1";
        MAX_USER_SESSIONS = 500;
        System.out.println("Application configuration loaded.");
    }

    static void display() {
        System.out.println("Application Name: " + APP_NAME);
        System.out.println("Version: " + VERSION);
        System.out.println("Maximum User Sessions: " + MAX_USER_SESSIONS);
    }

    static boolean supportsVersion(String version) {
        return VERSION.equals(version);
    }
}

public class Q04_ApplicationConfiguration {
    public static void main(String[] args) {
        AppConfig.display();

        System.out.println("Supports version 2.1? " + AppConfig.supportsVersion("2.1"));
        System.out.println("Supports version 3.0? " + AppConfig.supportsVersion("3.0"));
    }
}
