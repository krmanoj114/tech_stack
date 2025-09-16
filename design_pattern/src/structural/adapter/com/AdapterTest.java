package structural.adapter.com;

public class AdapterTest {
    public static void main(String[] args) {
        TypeCharger charger = new ChargeAdapter(new OldCharger());
        charger.charge();
    }
}
