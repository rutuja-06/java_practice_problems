public class LazySingleton {
    // 1. Starts as null (no object in memory yet)
    private static LazySingleton instance = null;

    // 2. Private constructor prevents external instantiation
    private LazySingleton(){
        System.out.println("-> LazySingleton instance created!");
    }

    // 3. Creates the object only on the very first call
    public static LazySingleton getInstance(){
        if(instance == null){
            instance = new LazySingleton();
        }
        return instance;
    }
}
