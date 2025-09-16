package creational.factorymethod.com;

public class ShapeFactory {
    public Shape getShape(String shapeType) {
        //Lets subclass decide which class to implement.
        if (shapeType.equalsIgnoreCase("Circle")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("Square")) {
            return new Square();
        } else {
            return null;
        }
    }
}
