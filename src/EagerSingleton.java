public class EagerSingleton {
    // 1. Instance is created immediately when the class is loaded
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    // 2. Private constructor prevents instantiation from other classes
    private EagerSingleton() {
        System.out.println("-> EagerSingleton instance created!");
    }

    // 3. Global access point returns the pre-created instance
    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}
