package device.decorator;

import device.Device;
import device.DeviceState;
import house.House;

public class ConsumptionMeter extends DeviceDecorator{

    private double onElectricityConsumption;
    private double onGasConsumption;
    private double onWaterConsumption;

    private transient double totalElectricityConsumed = 0;
    private transient double totalWaterConsumed = 0;
    private transient double totalGasConsumed = 0;

    public ConsumptionMeter(Device device, double onElectricityConsumption, double onGasConsumption, double onWaterConsumption) {
        super(device);
        this.onElectricityConsumption = onElectricityConsumption;
        this.onGasConsumption = onGasConsumption;
        this.onWaterConsumption = onWaterConsumption;
    }


    public void recordConsumption(){
        if(wrappedDevice.getDeviceState() == DeviceState.ON){
            System.out.println(getDeviceType() + " je ON");
            decreaseDurablity();

            totalElectricityConsumed += onElectricityConsumption;
            totalGasConsumed += onGasConsumption;
            totalWaterConsumed += onWaterConsumption;
        }
    }

    public double getTotalElectricityConsumed() {
        return totalElectricityConsumed;
    }

    public double getTotalWaterConsumed() {
        return totalWaterConsumed;
    }

    public double getTotalGasConsumed() {
        return totalGasConsumed;
    }

    public Device getWrappedDevice(){
        return wrappedDevice;
    }

    public double getOnElectricityConsumption() {
        return onElectricityConsumption;
    }

    public double getOnGasConsumption() {
        return onGasConsumption;
    }

    public double getOnWaterConsumption() {
        return onWaterConsumption;
    }

    @Override
    public void addAsObserver(House house) {
        wrappedDevice.addAsObserver(house);
    }
}
