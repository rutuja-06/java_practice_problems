//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    System.out.println("1. Program started...");

    // Nothing has been created yet!
    System.out.println("2. Doing other work before needing the Singleton...");

    // Accessing the Singleton instance
//    EagerSingleton s1 = EagerSingleton.getInstance();
//    EagerSingleton s2 = EagerSingleton.getInstance();

    // The object is created ONLY right here on the first call
//    LazySingleton s1 = LazySingleton.getInstance();
    // The second call skips creation and returns the existing object
//    LazySingleton s2 = LazySingleton.getInstance();

    // Creating two threads that try to get the Singleton at the exact same time
    Thread t1 = new Thread(() -> {
        SynchronizedSingleton s1 = SynchronizedSingleton.getInstance();
        System.out.println("Thread 1 got: " + s1.hashCode());
    });
    Thread t2 = new Thread(() -> {
        SynchronizedSingleton s2 = SynchronizedSingleton.getInstance();
        System.out.println("Thread 2 got: " + s2.hashCode());
    });

    t1.start();
    t2.start();

    // Verify both variables point to the exact same object
    System.out.println("2. Are both instances identical? " + (t1 == t2));
}
