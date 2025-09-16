package creational.abstractfactorypattern.com;

public class AbstractFactoryMethodTest  {
    public static void main(String[] args) {
        //Factory of factories creates families of related objects.
        GUIFactory factory;

        String os = "MAC";

        if(os.equalsIgnoreCase("Mac")) {
            factory = new MacFactory();
        } else {
            factory = new WindowFactory();
        }
        Application application = new Application(factory);
        application.renderUI();
    }
}
