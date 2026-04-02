package sportEquipment;

import report.ReportVisitor;
import report.Visitable;
import resident.Resident;
import resident.activity.Usable;

public class SportEquipment implements Visitable, Usable {

    private EquipmentType equipmentType;
    private transient boolean isUsed = false;

    public SportEquipment(EquipmentType equipmentType) {
        this.equipmentType = equipmentType;
    }

    public EquipmentType getEquipmentType() {
        return equipmentType;
    }

    public boolean isUsed() {
        return isUsed;
    }

    public void setUsed(boolean used) {
        isUsed = used;
    }

    public void use(Resident resident){
        isUsed = true;
        resident.setUsedEquipment(this);
        System.out.println(resident.getName() + " is using " + getEquipmentType());
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitSportEquipment(this);
    }
}
