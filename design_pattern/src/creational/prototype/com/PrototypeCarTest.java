package creational.prototype.com;

public class PrototypeCarTest {
    public static void main(String[] args) {
        //Creates object by cloning existing one
        PrototypeCar car1 = new PrototypeCar("car");
        try {
            PrototypeCar car2 = car1.clone();
            car2.showModel();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

    }
}
