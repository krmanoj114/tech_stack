package creational.abstractfactorypattern.com;

public class Application {
    private Button button;
    private ChecksBox checksbox;

    public Application(GUIFactory factory) {
        button = factory.createButton();
        checksbox  = factory.createCheckbox();
    }

    public void renderUI() {
        button.paint();
        checksbox.render();
    }
}
