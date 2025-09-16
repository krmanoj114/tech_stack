package creational.builder.com;

public class CarBuilderTest {
    public static void main(String[] args) {
        //Build complex objects step by step
        Car car = new CarBuilder()
                .buildEngine("V8")
                .buildGear("Automatic")
                .buildWheel("alloy")
                .build();
        car.showSpecs();
    }
}
