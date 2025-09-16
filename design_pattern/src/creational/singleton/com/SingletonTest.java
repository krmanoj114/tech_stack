package creational.singleton.com;

public class SingletonTest {

    public static void main(String[] args) {
        //Ensure only one instance of the class exists and provides a global access point.

        Singleton instance = Singleton.getInstance();
        instance.showMessage();

    }
}
