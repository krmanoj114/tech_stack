package creational.prototype.com;

public class PrototypeCar implements Cloneable {
    private final String model;

    public PrototypeCar(String model) {
        this.model = model;
    }
    public void showModel() {
        System.out.println("Car model:" +model);
    }
    public PrototypeCar clone() throws CloneNotSupportedException {
        return (PrototypeCar) super.clone();
    }

}
