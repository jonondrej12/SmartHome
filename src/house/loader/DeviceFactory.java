package house.loader;

import device.Device;
import device.decorator.ConsumptionMeter;
import device.devices.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class DeviceFactory {

    private static List<CD> getCDs(JSONObject wrappedDevice){
        JSONArray cds = wrappedDevice.getJSONArray("cds");
        List<CD> deviceCDs = new ArrayList<>();
        for (int i = 0; i < cds.length(); i++) {
            JSONObject cd = cds.getJSONObject(i);
            String cdName = cd.getString("name");
            deviceCDs.add(new CD(cdName));
        }
        return deviceCDs;
    }

    public static Device createDevice(double electricity, double gas, double water, JSONObject wrappedDevice, String type) {
        switch(type) {
            case "AIR_CONDITIONER":
                AirConditioner airConditioner = new AirConditioner();
                ConsumptionMeter trackedAC = new ConsumptionMeter(airConditioner, electricity, gas, water);
                return trackedAC;
            case "LIGHTS":
                Lights lights = new Lights();
                ConsumptionMeter trackedLights = new ConsumptionMeter(lights, electricity, gas, water);
                return trackedLights;
            case "FRIDGE":
                Fridge fridge = new Fridge(wrappedDevice.getInt("foodPortions"));
                ConsumptionMeter trackedFridge = new ConsumptionMeter(fridge, electricity, gas, water);
                return trackedFridge;
            case "TV":
                TV tv = new TV();
                ConsumptionMeter trackedTV = new ConsumptionMeter(tv, electricity, gas, water);
                return trackedTV;
            case "WASHING_MACHINE":
                WashingMachine washingMachine = new WashingMachine();
                ConsumptionMeter trackedWashingMachine = new ConsumptionMeter(washingMachine, electricity, gas, water);
                return trackedWashingMachine;
            case "CD_PLAYER":
                List<CD> deviceCDs = getCDs(wrappedDevice);
                CDPlayer cdPlayer = new CDPlayer(deviceCDs);
                ConsumptionMeter trackedCDPlayer = new ConsumptionMeter(cdPlayer, electricity, gas, water);
                return trackedCDPlayer;
            case "OUTDOOR_BLINDS":
                OutdoorBlinds outdoorBlinds = new OutdoorBlinds();
                ConsumptionMeter trackedBlinds = new ConsumptionMeter(outdoorBlinds, electricity, gas, water);
                return trackedBlinds;
            case "TELEPHONE":
                Telephone telephone = new Telephone();
                ConsumptionMeter trackedTelephone = new ConsumptionMeter(telephone, electricity, gas, water);
                return trackedTelephone;
            case "PLAY_STATION":
                PlayStation playStation = new PlayStation();
                ConsumptionMeter trackedPlayStation = new ConsumptionMeter(playStation, electricity, gas, water);
                return trackedPlayStation;
            default: throw new IllegalArgumentException("Unknown device type: " + type);
        }
    }
}
