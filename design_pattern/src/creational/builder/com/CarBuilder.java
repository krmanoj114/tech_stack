package creational.builder.com;

public class CarBuilder {
    private Car car = new Car();

    public CarBuilder buildEngine(String engine) {
        car.setEngine(engine);
        return this;
    }
    public CarBuilder buildWheel(String wheel) {
        car.setWheel(wheel);
        return this;
    }
    public CarBuilder buildGear(String gear) {
        car.setGear(gear);
        return this;
    }
    public Car build() {
        return car;
    }
}
