public class Singleton {
// 1. Private static instance
private static Singleton instance;

// 2. Private constructor (no external new)
private Singleton() { }
// 3. Public access point
// public static Singleton getInstance() {
// if (instance == null) {
// instance = new Singleton(); // create only once
// }
// return instance;
// }

public static synchronized Singleton getInstance() {
if (instance == null) {
instance = new Singleton(); // create only once
}
return instance;
}
}