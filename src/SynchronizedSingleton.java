public class SynchronizedSingleton {
    private static SynchronizedSingleton instance  = null;

    private SynchronizedSingleton(){
        System.out.println("-> SynchronizedSingleton instance created!");
    }

    // The 'synchronized' keyword locks the method to one thread at a time
    public static synchronized SynchronizedSingleton getInstance(){
        if(instance  == null){
            instance  = new SynchronizedSingleton();
        }
        return instance ;
    }
}
