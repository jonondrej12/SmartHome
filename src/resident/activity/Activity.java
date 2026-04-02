package resident.activity;

import resident.Resident;

public class Activity {
    private Resident resident;
    private Usable usedDeviceOrEquipment;

    public Activity(Resident resident, Usable usedDeviceOrEquipment) {
        this.resident = resident;
        this.usedDeviceOrEquipment = usedDeviceOrEquipment;
    }

    public Resident getResident() {
        return resident;
    }

    public Usable getUsedDeviceOrEquipment() {
        return usedDeviceOrEquipment;
    }
}
