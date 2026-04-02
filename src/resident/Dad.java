package resident;

import device.Device;
import device.DeviceType;
import device.devices.Fridge;
import event.Event;
import house.iterator.DeviceIterator;
import sportEquipment.EquipmentType;

import java.util.List;

public class Dad extends Resident {

    public Dad(String name, int age, int hoursTillHungry) {
        super(name, age, hoursTillHungry, ResidentType.DAD);
    }


    @Override
    public void useDeviceOrSportEquipment() {
        double random = Math.random();
        if(random < 0.5){
            findAndUseDevice(DeviceType.TV);
        }
        else{
            random = Math.random();
            if(random < 0.333){
                findAndUseSportEqupment(EquipmentType.BIKE);
            } else if (random < 0.666) {
                findAndUseSportEqupment(EquipmentType.RUNNING_SHOES);
            }
            else{
                findAndUseSportEqupment(EquipmentType.DUMBBELLS);
            }
        }
    }

    @Override
    public void addAsObserver() {
        //přídá otce jako observera ke všem zařízením
        DeviceIterator deviceIterator = house.getDeviceIterator();
        while (deviceIterator.hasNext()){
            deviceIterator.next().addObserver(this);
        }
        //přidá otce jako observera k lednicím
        List<Device> fridges = house.getAllDevicesOfType(DeviceType.FRIDGE);
        for(Device device : fridges){
            device.addObserver(this);
        }
    }


    @Override
    public void update(Event event) {
        if(isBusy()){
            return;
        }
        switch (event.getEventType()) {
            case DEVICE_BROKEN:
                System.out.println("DAD trying to repair");
                setBusy(true);
                Device sourceDevice = (Device) event.getSource();
                tryRepairDevice(sourceDevice);
                event.addHandler(this);
                break;
            case LOW_FOOD:
                setBusy(true);
                Fridge sourceFridge = (Fridge) event.getSource();
                refillFridge(sourceFridge);
                System.out.println("Dad has refilled the fridge");
                event.addHandler(this);
                break;
            default:
        }
    }

    private void lookForDeviceDocumentation(Device device){
        double random = Math.random();
        //dad can repair
        if(random < 0.5){
            device.setCanDadRepair(1);
        }
        //dad cannot repair
        else{
            device.setCanDadRepair(-1);
        }
    }

    private void callRepairman(Device device){
        device.repair();
        int randomPrice = (int)(Math.random() * 3000);
        device.increaseRepairCosts(randomPrice);
    }

    private void repair(Device device){
        device.repair();
    }

    private void tryRepairDevice(Device device){
        if(device.getCanDadRepair() == 0){
            lookForDeviceDocumentation(device);
        }
        if(device.getCanDadRepair() == 1){
            repair(device);
        }
        else if(device.getCanDadRepair() == -1){
            callRepairman(device);
        }
    }

    private void refillFridge(Fridge fridge){
        fridge.addFood(20);
    }

}
