package creational.builder.com;

public class Car {
    private String engine;
    private String wheel;
    private String gear;

    public void setEngine(String engine) {
        this.engine = engine;
    }
    public void setWheel(String wheel) {
        this.wheel = wheel;
    }
    public void setGear(String gear) {
        this.gear = gear;
    }

    public void showSpecs() {
        System.out.println("Car with Engine : " + engine+" and Wheel : " + wheel+" and Gear : " + gear);
    }
}
