package week_1;
class SingletonPatternExample {

    // Singleton Class
    static class Logger {

        // Single instance of Logger
        private static Logger instance;

        // Private constructor
        private Logger() {
            System.out.println("Logger instance created.");
        }

        // Method to get the single instance
        public static Logger getInstance() {
            if (instance == null) {
                instance = new Logger();
            }
            return instance;
        }

        // Logging method
        public void log(String message) {
            System.out.println("LOG: " + message);
        }
    }

    // Main method to test Singleton
    public static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        logger1.log("First log message.");

        Logger logger2 = Logger.getInstance();
        logger2.log("Second log message.");

        System.out.println("\nHashCode of logger1: " + logger1.hashCode());
        System.out.println("HashCode of logger2: " + logger2.hashCode());

        if (logger1 == logger2) {
            System.out.println("Only one Logger instance exists.");
        } else {
            System.out.println("Multiple Logger instances exist.");
        }
    }
}