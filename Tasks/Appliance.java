package Tasks;

public abstract class Appliance {
    abstract void Start();

}
interface RemoteControl{
    void controlRemotely();
}
class smartWashingMachine extends Appliance implements RemoteControl{
    @Override
    void Start() {
        System.out.println("The Smart Washing Machine has been Started");
    }

    @Override
    public void controlRemotely() {
        System.out.println("Control Your Smart Washing Machine");
    }
}
class smartRefrigerator extends Appliance implements RemoteControl{
    @Override
    void Start() {
        System.out.println("The Refrigerator has been Started");

    }

    @Override
    public void controlRemotely() {
        System.out.println("The Refrigerator's Temperature can be controlled");
    }
}
class Testing{
    public static void main(String[] args){
        Appliance WM1= new smartWashingMachine();
        WM1.Start();
        Appliance R1 = new smartRefrigerator();
        R1.Start();
        RemoteControl r1 = new smartWashingMachine();
        r1.controlRemotely();
    }
}