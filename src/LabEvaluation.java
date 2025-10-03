import java.util.ArrayList;
import java.util.List;
// Abstract class
abstract class SmartDevice {
    protected String deviceName;
    protected boolean status;

    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
        this.status = false;
    }
    public abstract void turnOn(boolean status);
    public abstract void turnOff(boolean status);
}
class Light extends SmartDevice {
    private String color;

    public Light(String deviceName) {
        super(deviceName);
        this.color = "White";
    }

    public void dimLight(int level) {
        System.out.println(deviceName + " dimmed to level " + level);
    }

    @Override
    public void turnOn(boolean status) {
        this.status = status;
        System.out.println(deviceName + " is turned ON.");
    }

    @Override
    public void turnOff(boolean status) {
        this.status = status;
        System.out.println(deviceName + " is turned OFF.");
    }
}
class ThermoStat extends SmartDevice {
    private double temperature;

    public ThermoStat(String deviceName) {
        super(deviceName);
        this.temperature = 22.0;
    }

    @Override
    public void turnOn(boolean status) {
        this.status = status;
        System.out.println(deviceName + " is turned ON.");
    }

    @Override
    public void turnOff(boolean status) {
        this.status = status;
        System.out.println(deviceName + " is turned OFF.");
    }
}
class SmartHome {
    private List<SmartDevice> devices;

    public SmartHome() {
        this.devices = new ArrayList<>();
    }

    public void addDevice(SmartDevice device) {
        devices.add(device);
        System.out.println(device.deviceName + " added to the SmartHome.");
    }

    public void turnOnAllDevices() {
        for (SmartDevice device : devices) {
            device.turnOn(true);
        }
    }

    public void turnOffAllDevices() {
        for (SmartDevice device : devices) {
            device.turnOff(false);
        }
    }
}
public class LabEvaluation {
    public static void main(String[] args) {
        SmartHome smartHome = new SmartHome();

        Light livingRoomLight = new Light("Living Room Light");
        ThermoStat thermostat = new ThermoStat("Thermostat");

        smartHome.addDevice(livingRoomLight);
        smartHome.addDevice(thermostat);

        System.out.println("\nTurning on all devices:");
        smartHome.turnOnAllDevices();

        System.out.println("\nDim the living room light:");
        livingRoomLight.dimLight(50);

        System.out.println("\nTurning off all devices:");
        smartHome.turnOffAllDevices();
    }
}

