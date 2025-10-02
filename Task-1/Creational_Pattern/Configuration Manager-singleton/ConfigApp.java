import java.util.Properties;

class ConfigurationManager {
    private static ConfigurationManager instance;
    private Properties settings;

    private ConfigurationManager() {
        settings = new Properties();
        settings.setProperty("database.url", "localhost:3306/mydb");
        settings.setProperty("app.theme", "dark");
        settings.setProperty("max.connections", "10");
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }

    public String getProperty(String key) {
        return settings.getProperty(key);
    }

    public void setProperty(String key, String value) {
        settings.setProperty(key, value);
    }
}

public class ConfigApp {
    public static void main(String[] args) {
        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();

        System.out.println("Are both instances same? " + (config1 == config2));

        System.out.println("Initial configuration:");
        System.out.println("Database URL: " + config1.getProperty("database.url"));
        System.out.println("App Theme: " + config1.getProperty("app.theme"));
        System.out.println("Max Connections: " + config1.getProperty("max.connections"));

        System.out.println("Changing theme to light:");
        config1.setProperty("app.theme", "light");
        System.out.println("Updated Theme from config2: " + config2.getProperty("app.theme"));

        System.out.println("Adding new property:");
        config1.setProperty("language", "english");
        System.out.println("Language from config2: " + config2.getProperty("language"));
    }
}