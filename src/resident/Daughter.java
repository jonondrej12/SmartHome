package resident;

import device.DeviceType;
import event.Event;
import sensor.Sensor;
import sensor.SensorType;
import sportEquipment.EquipmentType;

import java.util.List;
import java.util.Optional;

public class Daughter extends Resident{


    public Daughter(String name, int age, int hoursTillHungry) {
        super(name, age, hoursTillHungry, ResidentType.DAUGHTER);
    }


    @Override
    public void useDeviceOrSportEquipment() {
        double random = Math.random();
        if(random < 0.5){
            random = Math.random();
            if(random < 0.5){
                findAndUseDevice(DeviceType.PLAY_STATION);
            }
            else {
                findAndUseDevice(DeviceType.TELEPHONE);
            }
        }
        else{
            random = Math.random();
            if(random < 0.333){
                findAndUseSportEqupment(EquipmentType.BIKE);
            } else if (random < 0.666) {
                findAndUseSportEqupment(EquipmentType.JUMP_ROPE);
            }
            else{
                findAndUseSportEqupment(EquipmentType.YOGA_MAT);
            }
        }
    }

    private void takePetForAWalk(){
        Optional<Pet> optionalPet = house.pickRandomPet();
        if(optionalPet.isPresent()){
            Pet randomPet = optionalPet.get();
            randomPet.goForAWalk();
            System.out.println(getName() + " is taking " + randomPet.getName() + " for a walk");
            setCurrentRoom(null);
        }
        else{
            System.out.println("no pet found");
        }
    }

    @Override
    public void update(Event event) {
        switch (event.getEventType()) {
            case SUNNY:
             setBusy(true);
             takePetForAWalk();
             event.addHandler(this);
            default:
        }
    }

    @Override
    public void addAsObserver() {
        //přídá dceru jako observera ke všem senzorum počasí
        List<Sensor> sensors = house.getAllSensorsOfType(SensorType.WEATHER_SENSOR);
        for(Sensor sensor : sensors){
            sensor.addObserver(this);
        }
    }

}
