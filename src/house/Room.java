package house;

import device.Device;
import report.ReportVisitor;
import report.Visitable;
import sensor.Sensor;
import sportEquipment.SportEquipment;

import java.util.ArrayList;
import java.util.List;

public class Room implements Visitable {
    private  RoomType roomType;
    private  List<Sensor> sensors = new ArrayList<>();
    private  List<Device> devices = new ArrayList<>();
    private  List<SportEquipment> sportEquipment = new ArrayList<>();

    public Room(RoomType roomType) {
        this.roomType = roomType;
    }

    public void addSensor(Sensor sensor){
        sensors.add(sensor);
    }

    public void addDevice(Device device){
        devices.add(device);
    }

    public void addSportEquipment(SportEquipment equipment){
        sportEquipment.add(equipment);
    }

    public List<Device> getDevices() {
        return devices;
    }

    public List<Sensor> getSensors() {
        return sensors;
    }

    public List<SportEquipment> getSportEquipment() {
        return sportEquipment;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitRoom(this);
        for(Sensor sensor : getSensors()){
            sensor.accept(visitor);
        }
        for(Device device : getDevices()){
            device.accept(visitor);
        }
        for(SportEquipment sportEquipment : getSportEquipment()){
            sportEquipment.accept(visitor);
        }
    }
}
