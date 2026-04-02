package resident;

import event.Event;
import house.other.PetBowl;
import sensor.Sensor;
import sensor.SensorType;

import java.util.List;

public class Dog extends Pet{

    public Dog(String name, int age, int hoursTillHungry, PetBowl petBowl) {
        super(name, age, hoursTillHungry, petBowl, PetType.DOG);
    }

    @Override
    protected void spendFreeTime() {
        double random = Math.random();
        if(random < 0.5){
            System.out.println(getName() + " is wandering around household");
        }
        else {
            System.out.println(getName() + " is taking a nap");
        }
    }


    @Override
    public void update(Event event) {
        switch (event.getEventType()) {
            case INTRUDER:
                setBusy(true);
                scareIntruder();
                event.addHandler(this);
                break;
            default:
        }
    }

    private void scareIntruder(){
        System.out.println(getName() + " has scared intruder");
    }

    @Override
    public void addAsObserver() {
        //přídá psa jako observera ke všem senzorum narušitele
        List<Sensor> sensors = house.getAllSensorsOfType(SensorType.INTRUDER_SENSOR);
        for(Sensor sensor : sensors){
            sensor.addObserver(this);
        }
    }

}
