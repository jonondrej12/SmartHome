package resident;

import device.DeviceType;
import event.Event;
import house.other.PetBowl;
import sensor.Sensor;
import sensor.SensorType;
import sportEquipment.EquipmentType;

import java.util.List;

public class Mom extends Resident {


    public Mom(String name, int age, int hoursTillHungry) {
        super(name, age, hoursTillHungry, ResidentType.MOM);
    }


    @Override
    public void useDeviceOrSportEquipment() {
        double random = Math.random();
        if(random < 0.5){
            random = Math.random();
            if(random < 0.5){
                findAndUseDevice(DeviceType.TV);
            }
            else{
                findAndUseDevice(DeviceType.CD_PLAYER);
            }
        }
        else{
            random = Math.random();
            if(random < 0.5){
                findAndUseSportEqupment(EquipmentType.RUNNING_SHOES);
            }
            else{
                findAndUseSportEqupment(EquipmentType.YOGA_MAT);
            }
        }
    }


    @Override
    public void update(Event event) {
        if(isBusy()){
            return;
        }
        switch (event.getEventType()) {
            case SUNNY:
                setBusy(true);
                findAndUseDevice(DeviceType.WASHING_MACHINE);
                event.addHandler(this);
                break;
            case PET_BOWL_EMPTY:
                setBusy(true);
                Pet pet = (Pet) event.getSource();
                PetBowl petBowl = pet.getPetBowl();
                petBowl.refill(this);
                event.addHandler(this);
                break;
            default:
        }

    }

    @Override
    public void addAsObserver() {
        //přídá matku jako observera ke všem senzorum počasí
        List<Sensor> sensors = house.getAllSensorsOfType(SensorType.WEATHER_SENSOR);
        for(Sensor sensor : sensors){
            sensor.addObserver(this);
        }
        //přidá matku jako observera ke všm domácím mazlíčkům
        List<Pet> pets = house.getPets();
        for(Pet pet : pets){
            pet.addObserver(this);
        }
    }


}
