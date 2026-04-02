package house;

import device.Device;
import device.DeviceType;
import house.iterator.DeviceIterator;
import house.iterator.SensorIterator;
import house.iterator.SportEquipmentIterator;
import report.ReportVisitor;
import report.Visitable;
import resident.Pet;
import resident.Resident;
import sensor.Sensor;
import sensor.SensorType;
import sportEquipment.EquipmentType;
import sportEquipment.SportEquipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;

public class House implements Visitable {

    private String address;
    private  List<Floor> floors = new ArrayList<>();
    private  List<Resident> residents = new ArrayList<>();
    private  List<Pet> pets = new ArrayList<>();

    public House(String adress) {
        this.address = adress;
    }

    public String getAdress() {
        return address;
    }

    public void addFloor(Floor floor){
        floors.add(floor);
    }

    public List<Floor> getFloors() {
        return floors;
    }

    public List<Resident> getResidents() {
        return residents;
    }

    public void addResident(Resident resident) {
        residents.add(resident);
        resident.setHouse(this);
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void addPet(Pet pet) {
        pets.add(pet);
        pet.setHouse(this);
    }

    public DeviceIterator getDeviceIterator() {
        return new DeviceIterator(this);
    }

    public SensorIterator getSensorIterator() {
        return new SensorIterator(this);
    }

    public SportEquipmentIterator getSportEquipmentIterator(){
        return new SportEquipmentIterator(this);
    }

    public Optional<Device> getRandomDeviceOfType(DeviceType deviceType){
        DeviceIterator deviceIterator = getDeviceIterator();

        List<Device> wantedDevices = new ArrayList<>();
        while (deviceIterator.hasNext()){
            Device device = deviceIterator.next();
            if(device.getDeviceType() == deviceType){
                wantedDevices.add(device);
            }
        }

        if(!wantedDevices.isEmpty()){
            int randomIndex = (int)(Math.random() * wantedDevices.size());
            return Optional.of(wantedDevices.get(randomIndex));
        }
        else{
            return Optional.empty();
        }
    }

    public Optional<SportEquipment> getRandomSportEquipmentOfType(EquipmentType sportEquipmentType){
        SportEquipmentIterator equipmentIterator = getSportEquipmentIterator();

        List<SportEquipment> wantedEquimpent = new ArrayList<>();
        while (equipmentIterator.hasNext()){
            SportEquipment sportEquipment = equipmentIterator.next();
            if(sportEquipment.getEquipmentType() == sportEquipmentType){
                wantedEquimpent.add(sportEquipment);
            }
        }

        if(!wantedEquimpent.isEmpty()){
            int randomIndex = (int)(Math.random() * wantedEquimpent.size());
            return Optional.of(wantedEquimpent.get(randomIndex));
        }
        else{
            return Optional.empty();
        }
    }

    public Optional<Pet> pickRandomPet(){
        if(!pets.isEmpty()){
            int randomIndex = (int)(Math.random() * pets.size());
            return Optional.of(pets.get(randomIndex));
        }
        else{
            return Optional.empty();
        }
    }

    public Optional<Room> findRoomWithDevice(Device device){
        for(Floor floor : floors){
            for(Room room : floor.getRooms()){
                if(room.getDevices().contains(device)){
                    return Optional.of(room);
                }
            }
        }
        return Optional.empty();
    }

    public Optional<Room> findRoomWithSportEquipment(SportEquipment sportEquipment){
        for(Floor floor : floors){
            for(Room room : floor.getRooms()){
                if(room.getSportEquipment().contains(sportEquipment)){
                    return Optional.of(room);
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitHouse(this);
        for(Floor floor : getFloors()){
            floor.accept(visitor);
        }
        for(Resident resident : getResidents()){
            resident.accept(visitor);
        }
        for(Pet pet : getPets()){
            pet.accept(visitor);
        }
    }

    public static void saveHouse(House house, String filename) {
        // PrettyPrinting = čitelný JSON
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (FileWriter writer = new FileWriter(filename)) {
            gson.toJson(house, writer);
            System.out.println("House saved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Device> getAllDevicesOfType(DeviceType deviceType){
        DeviceIterator deviceIterator = getDeviceIterator();

        List<Device> devices = new ArrayList<>();
        while (deviceIterator.hasNext()){
            Device device = deviceIterator.next();
            if(device.getDeviceType() == deviceType){
                devices.add(device);
            }
        }
        return devices;
    }


    public List<Sensor> getAllSensorsOfType(SensorType sensorType){
        SensorIterator sensorIterator = getSensorIterator();

        List<Sensor> sensors = new ArrayList<>();
        while (sensorIterator.hasNext()){
            Sensor sensor = sensorIterator.next();
            if(sensor.getSensorType() == sensorType){
                sensors.add(sensor);
            }
        }
        return sensors;
    }
}
