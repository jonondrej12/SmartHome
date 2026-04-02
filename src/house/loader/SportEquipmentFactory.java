package house.loader;

import sportEquipment.EquipmentType;
import sportEquipment.SportEquipment;

public class SportEquipmentFactory {

    public static SportEquipment createEquipment(String type) {
        switch(type) {
            case "BIKE": return new SportEquipment(EquipmentType.BIKE);
            case "RUNNING_SHOES": return new SportEquipment(EquipmentType.RUNNING_SHOES);
            case "DUMBBELLS": return new SportEquipment(EquipmentType.DUMBBELLS);
            case "YOGA_MAT": return new SportEquipment(EquipmentType.YOGA_MAT);
            case "BASKETBALL": return new SportEquipment(EquipmentType.BASKETBALL);
            case "JUMP_ROPE": return new SportEquipment(EquipmentType.JUMP_ROPE);
            default: throw new IllegalArgumentException("Unknown sensor type: " + type);
        }
    }
}
