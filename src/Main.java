import device.Device;
import device.decorator.ConsumptionMeter;
import device.devices.*;
import house.House;
import house.iterator.DeviceIterator;
import house.iterator.SensorIterator;
import house.loader.HouseLoader;
import report.ReportGenerator;
import resident.*;

public class Main {

    public static void main(String[] args) throws Exception {
        HouseLoader houseLoader = new HouseLoader();
        House house = houseLoader.loadHouse("houseConfig.json");



        for (int i = 0; i < 300; i++) {
            System.out.println("tick " + i);

            DeviceIterator deviceIterator = house.getDeviceIterator();
            SensorIterator sensorIterator = house.getSensorIterator();

            //senzory + zařízení generují události
            while(sensorIterator.hasNext()){
                sensorIterator.next().generateEvent();
            }
            while(deviceIterator.hasNext()){
                deviceIterator.next().generateEvent();
            }
            //siumlace mazlíčků a obyvatel
            for(Pet pet : house.getPets()){
                pet.simulatePet();
            }
            for(Resident resident : house.getResidents()){
                resident.simulateResident();
            }

            deviceIterator = house.getDeviceIterator();
            //zaznamenání spotřeby spuštěných zařízení
            while(deviceIterator.hasNext()){
               ConsumptionMeter trackedDevice = (ConsumptionMeter) deviceIterator.next();
               trackedDevice.recordConsumption();

               Device device = trackedDevice.getWrappedDevice();
               if(device instanceof OutdoorBlinds){
                   device.turnOff();
               }
            }
            //reset obyvatel pro další tik - uvolnění zařízení, náčiní co používali a nastavení isBusy na false
            for(Resident resident : house.getResidents()){
                resident.resetResident();
            }
            for(Pet pet : house.getPets()){
                pet.resetPet();
            }


        }


        ReportGenerator reportGenerator = new ReportGenerator(house);
        reportGenerator.generateHouseConfigurationReport();
        reportGenerator.generateEventReport();
        reportGenerator.generateActivityAndUsageReport();
        reportGenerator.generateConsumptionReport();

     //   house.saveHouse(house, "house.json");




    }

}