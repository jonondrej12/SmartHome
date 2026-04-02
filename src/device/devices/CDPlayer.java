package device.devices;

import device.Device;
import device.DeviceState;
import device.DeviceType;
import event.Event;
import event.EventType;
import house.House;
import resident.Resident;

import java.util.List;

public class CDPlayer extends Device {

    private transient CD actualCD;
    private List<CD> cds;

    public CDPlayer(List<CD> cds) {
        super(DeviceType.CD_PLAYER);
        this.cds = cds;
    }

    @Override
    public void generateEvent() {
        if (getDeviceState() == DeviceState.BROKEN) {
            Event deviceBrokenEvent = new Event(EventType.DEVICE_BROKEN, this, getTargets());
            System.out.println("NEW EVENT CD PLAYER BROKEN");
            notifyObservers(deviceBrokenEvent);
        }
    }

    @Override
    public void use(Resident resident) {
        turnOn();
        resident.setUsedDevice(this);
        insertCD(pickRandom());
        if (actualCD != null) {
            System.out.println(resident.getName() + " is listening to " + actualCD.getName());
        }
    }

    public void insertCD(CD cd){
        actualCD = cd;
    }

    private CD pickRandom(){
        int randomIndex = (int)(Math.random() * cds.size());
        return cds.get(randomIndex);
    }


    @Override
    public void update(Event event) {

    }

    @Override
    public void addAsObserver(House house){    }
}
