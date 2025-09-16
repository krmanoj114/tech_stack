package creational.abstractfactorypattern.com;

public class MacFactory implements GUIFactory {
    public Button createButton() {
        return new MacButton();
    }

    public ChecksBox createCheckbox() {
        return new MacCheckbox();
    }


}