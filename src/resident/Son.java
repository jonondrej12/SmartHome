package resident;

import device.DeviceType;
import event.Event;
import sensor.Sensor;
import sensor.SensorType;
import sportEquipment.EquipmentType;

import java.util.List;

public class Son extends Resident{

    public Son(String name, int age, int hoursTillHungry) {
        super(name, age, hoursTillHungry, ResidentType.SON);
    }


    @Override
    public void useDeviceOrSportEquipment() {
        double random = Math.random();
        if(random < 0.5){
            random = Math.random();
            if(random < 0.4){
                findAndUseDevice(DeviceType.TV);
            }
            else {
                findAndUseDevice(DeviceType.PLAY_STATION);
            }
        }
        else{
            random = Math.random();
            if(random < 0.333){
                findAndUseSportEqupment(EquipmentType.BIKE);
            } else if (random < 0.666) {
                findAndUseSportEqupment(EquipmentType.BASKETBALL);
            }
            else{
                findAndUseSportEqupment(EquipmentType.DUMBBELLS);
            }
        }
    }

    private void callPolice(){
        findAndUseDevice(DeviceType.TELEPHONE);
    }

    @Override
    public void update(Event event) {
        switch (event.getEventType()) {
            case INTRUDER:
                setBusy(true);
                callPolice();
                event.addHandler(this);
                break;
            default:
        }
    }

    @Override
    public void addAsObserver() {
        //přídá syna jako observera ke všem senzorum narušitele
        List<Sensor> sensors = house.getAllSensorsOfType(SensorType.INTRUDER_SENSOR);
        for(Sensor sensor : sensors){
            sensor.addObserver(this);
        }
    }


}
