public class AppConfig {

    // Create the instance when the class is initialized
    private static final AppConfig INSTANCE = new AppConfig();

    // Prevent external object creation
    private AppConfig() {
    }

    // Global access point
    public static AppConfig getInstance() {
        return INSTANCE;
    }

    public void showConfig() {
        System.out.println("Application configuration loaded");
    }
}
