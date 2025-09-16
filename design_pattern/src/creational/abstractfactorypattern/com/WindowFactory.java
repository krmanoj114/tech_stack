package creational.abstractfactorypattern.com;


public class WindowFactory implements GUIFactory {
    public Button createButton() {
        return new WindowButton();
    }
    public ChecksBox createCheckbox() {
        return new WindowsCheckbox();
    }

}
