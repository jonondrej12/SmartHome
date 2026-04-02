package device.devices;

import device.Device;
import device.DeviceState;
import device.DeviceType;
import event.Event;
import event.EventType;
import house.House;
import resident.Resident;

public class Fridge extends Device {

    private int foodPortions;

    public Fridge(int foodPortions) {
        super(DeviceType.FRIDGE);
        this.foodPortions = foodPortions;
        turnOn();
    }

    @Override
    public void generateEvent() {
        if (getDeviceState() == DeviceState.BROKEN) {
            Event deviceBrokenEvent = new Event(EventType.DEVICE_BROKEN, this, getTargets());
            System.out.println("NEW EVENT FRIDGE BROKEN");
            notifyObservers(deviceBrokenEvent);
            eventsGenerated.add(deviceBrokenEvent);
        }
        else if(foodPortions < 2){
            Event lowFoodEvent = new Event(EventType.LOW_FOOD, this, getTargets());
            System.out.println("NEW EVENT LOW FOOD");
            notifyObservers(lowFoodEvent);
            eventsGenerated.add(lowFoodEvent);
        }
    }

    @Override
    public void update(Event event) {
    }

    public int getFoodPortions() {
        return foodPortions;
    }

    public void decreaseFood(){
            foodPortions--;
    }

    @Override
    public void repair(){
        super.repair();
        setDeviceState(DeviceState.ON);
    }

    @Override
    protected double getDurabilityDecreaseRate(){
        return 1;
    }

    public void addFood(int portions){
        foodPortions += portions;
    }

    @Override
    public void use(Resident resident) {
        if (foodPortions <= 0) {
            System.out.println(resident.getName() + " wanted to eat, but no food in fridge");
            return;
        }

        foodPortions--;
        resident.setHoursWithoutFood(0);
        resident.setHungry(false);
        System.out.println(resident.getName() + " ate food");
    }

    @Override
    public void addAsObserver(House house){    }

}
