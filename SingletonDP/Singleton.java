package SingletonDP;
public class Singleton {
// 1. Private static instance
private static final Singleton INSTANCE = new Singleton();

// 2. Private constructor (no external new)
private Singleton() { }


// Eager Initialization
public static Singleton getInstance() { return INSTANCE; }



// 3. Public access point
// public static Singleton getInstance() {
// if (instance == null) {
// instance = new Singleton(); // create only once
// }
// return instance;
// }




// lazy initialization | 
// public static synchronized Singleton getInstance() {
// if (instance == null) {
// instance = new Singleton(); // create only once
// }
// return instance;
// }
}