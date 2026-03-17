package Tasks;

interface SmartDevice {
    void turnOn();
    void turnOff();
}

class SmartLight implements SmartDevice {
    @Override
    public void turnOn() {
        System.out.println("Light turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Light turned OFF");
    }
}

class SmartFan implements SmartDevice {
    @Override
    public void turnOn() {
        System.out.println("Fan turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Fan turned OFF");
    }
}

class MainTest {
    public static void main(String[] args) {

        SmartDevice d1 = new SmartLight();
        SmartDevice d2 = new SmartFan();

        d1.turnOn();
        d2.turnOn();

        d1.turnOff();
        d2.turnOff();
    }
}