package house;

import report.ReportVisitor;
import report.Visitable;

import java.util.ArrayList;
import java.util.List;

public class Floor implements Visitable {
    private  int floorNumber;
    List<Room> rooms = new ArrayList<>();

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public void addRoom(Room room){
        rooms.add(room);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    @Override
    public void accept(ReportVisitor visitor) {
        visitor.visitFloor(this);
        for(Room room : getRooms()){
            room.accept(visitor);
        }
    }
}
