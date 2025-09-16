package structural.adapter.com;

public class ChargeAdapter implements TypeCharger{
    private OldCharger oldCharger;

    public ChargeAdapter(OldCharger oldCharger) {
        this.oldCharger = oldCharger;
    }

    @Override
    public void charge() {
        oldCharger.chargeWithPin(); //adapt to new charger
    }
}
