package resident;

import device.Device;
import device.DeviceType;
import device.decorator.ConsumptionMeter;
import event.EventSubject;
import house.House;
import house.Room;
import observer.Observer;
import report.ReportVisitor;
import report.Visitable;
import resident.activity.Activity;
import sportEquipment.EquipmentType;
import sportEquipment.SportEquipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class Resident implements Observer, EventSubject, Visitable {

    private String name;
    private int age;
    private ResidentType residentType;
    private final int hoursTillHungry;
    private transient boolean busy = false;
    private transient int hoursWithoutFood = 0;
    private transient boolean hungry = false;
    protected transient House house;
    private transient Room currentRoom;

    protected transient Device usedDevice = null;
    protected transient SportEquipment usedEquipment = null;
    protected transient Device wantedDevice = null;
    protected transient SportEquipment wantedSportEquipment = null;

    protected transient List<Activity> activitiesPerformed = new ArrayList<>();

    public Resident(String name, int age, int hoursTillHungry, ResidentType residentType) {
        this.name = name;
        this.age = age;
        this.hoursTillHungry = hoursTillHungry;
        this.residentType = residentType;
    }

    protected abstract void useDeviceOrSportEquipment();

    public boolean isBusy() {
        return busy;
    }

    public void setBusy(boolean busy) {
        this.busy = busy;
    }

    public int getHoursWithoutFood() {
        return hoursWithoutFood;
    }

    public void increaseHoursWithoutFood() {
        this.hoursWithoutFood = hoursWithoutFood+1;
    }

    public int getHoursTillHungry() {
        return hoursTillHungry;
    }

    public void setHungry(boolean hungry) {
        this.hungry = hungry;
    }

    public boolean isHungry() {
        return hungry;
    }

    public void setHouse(House house) {
        this.house = house;
    }

    private void goEat(){
        findAndUseDevice(DeviceType.FRIDGE);
    }

    public int getAge() {
        return age;
    }

    public ResidentType getResidentType() {
        return residentType;
    }

    public void simulateResident() {
        if(isHungry()){
            goEat();
        }
        else{
            increaseHoursWithoutFood();
        }
        if(!isBusy()){
            if(wantedDevice != null){
                useWantedDevice(wantedDevice);
            } else if (wantedSportEquipment != null) {
                useWantedSportEquipment(wantedSportEquipment);
            } else{
                useDeviceOrSportEquipment();
            }
        }
        if(getHoursWithoutFood() >= getHoursTillHungry()){
            setHungry(true);
        }
    }

    protected void useWantedDevice(Device device){
        if(!device.isSomeoneUsing()) {
            ConsumptionMeter consumptionMeter = (ConsumptionMeter) device;

            consumptionMeter.use(this);
            consumptionMeter.recordConsumption();
            usedDevice = device;
            wantedDevice = null;
        }
        else{
            System.out.println(getName() + " waiting for " + device.getDeviceType());
        }
    }

    protected void useWantedSportEquipment(SportEquipment sportEquipment){
        if(!sportEquipment.isUsed()) {
            sportEquipment.use(this);
            usedEquipment = sportEquipment;
            wantedSportEquipment = null;
        }
        else{
            System.out.println(getName() + " waiting for " + sportEquipment.getEquipmentType());
        }
    }

    protected void moveToRoomWithSportEquipment(SportEquipment sportEquipment) {
        Optional<Room> optionalRoom = house.findRoomWithSportEquipment(sportEquipment);
        if(optionalRoom.isPresent()){
            Room room = optionalRoom.get();
            currentRoom = room;
            System.out.println(getName() + " is going to " + room.getRoomType());
        }
        else{
            System.out.println("Sport equipment not found");
        }
    }

    protected void moveToRoomWithDevice(Device device) {
        Optional<Room> optionalRoom = house.findRoomWithDevice(device);
        if(optionalRoom.isPresent()){
            Room room = optionalRoom.get();
            currentRoom = room;
            System.out.println(getName() + " is going to " + room.getRoomType());
        }
        else{
            System.out.println("Device not found");
        }
    }

    protected void findAndUseDevice(DeviceType type){
        Optional<Device> optionalDevice = house.getRandomDeviceOfType(type);
        if (optionalDevice.isPresent()) {

            Device device = optionalDevice.get();
            if(!device.isSomeoneUsing()) {
                moveToRoomWithDevice(device);
                device.use(this);
                Activity activity = new Activity(this, device);
                activitiesPerformed.add(activity);
            }
            else{
                System.out.println(getName() + " is waiting for " + device.getDeviceType());
                wantedDevice = device;
            }
        } else {
            System.out.println(type + " DEVICE NOT FOUND");
        }
    }

    protected void findAndUseSportEqupment(EquipmentType type){
        Optional<SportEquipment> optionalEquipment = house.getRandomSportEquipmentOfType(type);
        if(optionalEquipment.isPresent()){
            SportEquipment sportEquipment = optionalEquipment.get();
            if(!sportEquipment.isUsed()){
                moveToRoomWithSportEquipment(sportEquipment);
                sportEquipment.use(this);
                Activity activity = new Activity(this, sportEquipment);
                activitiesPerformed.add(activity);
            }
            else{
                System.out.println(getName() + " is waiting for " + sportEquipment.getEquipmentType());
                wantedSportEquipment = sportEquipment;
            }
        }
        else{
            System.out.println("sportovní náčini" + type + " nenalezeno");
        }
    }


    private void stopUsingDevice(){
        if(usedDevice != null){
            usedDevice.setSomeoneUsing(false);
            usedDevice.turnOff();
            System.out.println(name + " vypíná " + usedDevice.getDeviceType());
            setUsedDevice(null);
        }
    }

    public void resetResident(){
        stopUsingDevice();
        if(usedEquipment != null){
            usedEquipment.setUsed(false);
            usedEquipment = null;
        }
        if(isBusy()){
            setBusy(false);
        }
    }

    public String getName() {
        return name;
    }

    public void setHoursWithoutFood(int hoursWithoutFood) {
        this.hoursWithoutFood = hoursWithoutFood;
    }

    public void setUsedDevice(Device usedDevice) {
        this.usedDevice = usedDevice;
    }

    public void setUsedEquipment(SportEquipment usedEquipment) {
        this.usedEquipment = usedEquipment;
    }

    public void setWantedDevice(Device wantedDevice) {
        this.wantedDevice = wantedDevice;
    }

    public void setWantedSportEquipment(SportEquipment wantedSportEquipment) {
        this.wantedSportEquipment = wantedSportEquipment;
    }

    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitResident(this);
    }

    public List<Activity> getActivitiesPerformed() {
        return activitiesPerformed;
    }

    public abstract void addAsObserver();
}
