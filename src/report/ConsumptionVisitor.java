package report;

import device.Device;
import device.decorator.ConsumptionMeter;
import house.Floor;
import house.House;
import house.Room;
import resident.Dad;
import resident.Pet;
import resident.Resident;
import sensor.Sensor;
import sportEquipment.SportEquipment;

public class ConsumptionVisitor implements  ReportVisitor{
    private StringBuilder output = new StringBuilder();
    private double totalElectricity = 0;
    private double totalGas = 0;
    private double totalWater = 0;
    private double totalRepairCosts = 0;

    private void insertNewRow(){
        String nl = System.lineSeparator();
        output.append(nl);
    }

    private double roundToTwoDecimals(double value){
        return Math.round(value * 100.0) / 100.0;
    }

    @Override
    public void visitHouse(House house) {

    }

    @Override
    public void visitFloor(Floor floor) {
        output.append("FLOOR: " + floor.getFloorNumber());
        insertNewRow();
    }

    @Override
    public void visitRoom(Room room) {
        output.append("  ROOM: " + room.getRoomType());
        insertNewRow();
    }

    @Override
    public void visitSensor(Sensor sensor) {

    }

    @Override
    public void visitDevice(Device device) {
        output.append("   DEVICE: " + device.getDeviceType());
        insertNewRow();
        if(device instanceof ConsumptionMeter){
            ConsumptionMeter consumptionMeter = (ConsumptionMeter) device;

            output.append("    Consumption per hour of running: ");
            insertNewRow();
            output.append("     electricity: " + consumptionMeter.getOnElectricityConsumption() + " kWh");
            insertNewRow();
            output.append("     gas: " + consumptionMeter.getOnGasConsumption() + " m³");
            insertNewRow();
            output.append("     water: " + consumptionMeter.getOnWaterConsumption() + " l");

            output.append("    Total consumption: ");
            insertNewRow();
            output.append("     electricity: " + roundToTwoDecimals(consumptionMeter.getTotalElectricityConsumed()) + " kWh");
            insertNewRow();
            output.append("     gas: " + roundToTwoDecimals(consumptionMeter.getTotalGasConsumed()) + " m³");
            insertNewRow();
            output.append("     water: " + roundToTwoDecimals(consumptionMeter.getTotalWaterConsumed()) + " l");
            insertNewRow();
            output.append("    Total repair costs: " + roundToTwoDecimals(consumptionMeter.getTotalRepairCosts()) + " Kč");
            insertNewRow();

            totalElectricity += roundToTwoDecimals(consumptionMeter.getTotalElectricityConsumed());
            totalGas += roundToTwoDecimals(consumptionMeter.getTotalGasConsumed());
            totalWater += roundToTwoDecimals(consumptionMeter.getTotalWaterConsumed());
            totalRepairCosts += roundToTwoDecimals(consumptionMeter.getTotalRepairCosts());
        }
    }

    @Override
    public void visitSportEquipment(SportEquipment sportEquipment) {

    }

    @Override
    public void visitResident(Resident resident) {
    }

    @Override
    public void visitPet(Pet pet) {

    }

    private void appendTotal(){
        output.append("TOTAL");
        insertNewRow();

        output.append(" total electricity consumed: " + totalElectricity + " kWh");
        insertNewRow();
        output.append(" total gas consumed: " + totalGas + " m³");
        insertNewRow();
        output.append(" total water consumed: " + totalWater + " l");
        insertNewRow();
        output.append(" total reapir costs: " + totalRepairCosts + " Kč");
        insertNewRow();
    }

    public String getReport() {
        appendTotal();
        return output.toString();
    }
}
