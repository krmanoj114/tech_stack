package creational.factorymethod.com;

public class FactoryMethodTest {
    public static void main(String[] args) {
        //Let's subclass deciede which class to instantiate.
        ShapeFactory shapeFactory = new ShapeFactory();
        Shape square = shapeFactory.getShape("square");
        if (square != null) {
            square.draw();
        } else {
            System.out.println("Shape is null");
        }

    }
}
