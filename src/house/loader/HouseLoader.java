package house.loader;

import device.Device;
import house.Floor;
import house.House;

import house.Room;
import house.iterator.DeviceIterator;
import org.json.JSONObject;
import org.json.JSONArray;
import resident.Pet;
import resident.Resident;
import sensor.Sensor;
import sportEquipment.SportEquipment;

import java.nio.file.Files;
import java.nio.file.Paths;


public class HouseLoader {

    private static RoomFactory roomFactory = new RoomFactory();
    private static SensorFactory sensorFactory = new SensorFactory();
    private static DeviceFactory deviceFactory = new DeviceFactory();
    private static SportEquipmentFactory sportEquipmentFactory = new SportEquipmentFactory();
    private static ResidentFactory residentFactory = new ResidentFactory();
    private static PetFactory petFactory = new PetFactory();

    private static JSONObject loadJson(String filename) throws Exception {
        String content = new String(Files.readAllBytes(Paths.get(filename)));
        return new JSONObject(content);
    }

    public static House loadHouse(String filename) throws Exception {
        JSONObject houseJson = loadJson(filename);

        // Dům
        String address = houseJson.getString("address");
        System.out.println("House address: " + address);
        House house = new House(address);

        //patra
        JSONArray floors = houseJson.getJSONArray("floors");
        for (int i = 0; i < floors.length(); i++) {
            JSONObject floor = floors.getJSONObject(i);
            int floorNumber = floor.getInt("floorNumber");
            System.out.println("Floor " + floorNumber);

            Floor createdFloor = new Floor(floorNumber);
            house.addFloor(createdFloor);

            //mistnosti
            JSONArray rooms = floor.getJSONArray("rooms");
            for (int j = 0; j < rooms.length(); j++) {
                JSONObject room = rooms.getJSONObject(j);
                String roomType = room.getString("roomType");

                System.out.println(" Room: " + roomType);
                Room createdRoom = roomFactory.createRoom(roomType);
                createdFloor.addRoom(createdRoom);

                // senzory
                JSONArray sensors = room.getJSONArray("sensors");
                for (int k = 0; k < sensors.length(); k++) {
                    JSONObject sensor = sensors.getJSONObject(k);
                    String sensorType = sensor.getString("sensorType");

                    System.out.println(" sensor type: " + sensorType);
                    Sensor createdSensor = sensorFactory.createSensor(sensorType);
                    createdRoom.addSensor(createdSensor);
                }

                // zařízení
                JSONArray devices = room.getJSONArray("devices");
                for (int l = 0; l < devices.length(); l++) {
                    JSONObject device = devices.getJSONObject(l);
                    double electricity = device.getDouble("onElectricityConsumption");
                    double gas = device.getDouble("onGasConsumption");
                    double water = device.getDouble("onWaterConsumption");
                    JSONObject wrappedDevice = device.getJSONObject("wrappedDevice");
                    String deviceType = device.getString("deviceType");

                    System.out.println(" device type: " + deviceType);
                    Device createdDevice = deviceFactory.createDevice(electricity, gas, water, wrappedDevice, deviceType);
                    createdRoom.addDevice(createdDevice);
                }

                // sportovní vybavení
                JSONArray sportEquipments = room.getJSONArray("sportEquipment");
                for (int m = 0; m < sportEquipments.length(); m++) {
                    JSONObject sportEquip = sportEquipments.getJSONObject(m);
                    String equipmentType = sportEquip.getString("equipmentType");

                    System.out.println(" equipment type: " + equipmentType);
                    SportEquipment createdEquipment = sportEquipmentFactory.createEquipment(equipmentType);
                    createdRoom.addSportEquipment(createdEquipment);
                }
            }
        }

        //obyvatele
        JSONArray residents = houseJson.getJSONArray("residents");
        for (int j = 0; j < residents.length(); j++) {
            JSONObject resident = residents.getJSONObject(j);
            String name = resident.getString("name");
            int age = resident.getInt("age");
            String residentType = resident.getString("residentType");
            int hoursTillHungry = resident.getInt("hoursTillHungry");

            Resident createdResident = residentFactory.createResident(name, age, residentType, hoursTillHungry);
            house.addResident(createdResident);
        }

        //domaci mazlicci
        JSONArray pets = houseJson.getJSONArray("pets");
        for (int j = 0; j < pets.length(); j++) {
            JSONObject pet = pets.getJSONObject(j);
            String name = pet.getString("name");
            int age = pet.getInt("age");
            String residentType = pet.getString("petType");
            int hoursTillHungry = pet.getInt("hoursTillHungry");
            JSONObject petBowl = pet.getJSONObject("petBowl");

            Pet createdPet = petFactory.createPet(name, age, residentType, hoursTillHungry, petBowl);
            house.addPet(createdPet);
        }

        addObserversToPublishers(house);

        return house;
    }

    private static void addObserversToPublishers(House house){
        //přidání obyvatel a mazlíčků jako observery k příslušným senzorum/zařízením
        for(Resident resident : house.getResidents()){
            resident.addAsObserver();
        }
        for(Pet pet : house.getPets()){
            pet.addAsObserver();
        }
        //přidání zařízení jako observery k příslušným senzorum
        DeviceIterator deviceIterator = house.getDeviceIterator();
        while(deviceIterator.hasNext()){
            deviceIterator.next().addAsObserver(house);
        }
    }

}