package device.devices;

import device.Device;
import device.DeviceState;
import device.DeviceType;
import event.Event;
import event.EventType;
import house.House;
import resident.Resident;

public class WashingMachine extends Device {

    public WashingMachine() {
        super(DeviceType.WASHING_MACHINE);
    }


    @Override
    public void update(Event event) {

    }

    @Override
    public void generateEvent() {
        if (getDeviceState() == DeviceState.BROKEN) {
            Event deviceBrokenEvent = new Event(EventType.DEVICE_BROKEN, this, getTargets());
            System.out.println("NEW EVENT WASHING MACHINE BROKEN");
            notifyObservers(deviceBrokenEvent);
            eventsGenerated.add(deviceBrokenEvent);
        }
    }

    @Override
    public void use(Resident resident) {
        if (getDeviceState() != DeviceState.BROKEN) {
            turnOn();
            resident.setUsedDevice(this);

            System.out.println(resident.getName() + " is using washing machine");
        }
    }

    @Override
    public void addAsObserver(House house){   }

}
