package house.loader;

import house.Room;
import house.RoomType;

public class RoomFactory {

    public static Room createRoom(String type) {
        switch(type) {
            case "LIVING_ROOM": return new Room(RoomType.LIVING_ROOM);
            case "KITCHEN": return new Room(RoomType.KITCHEN);
            case "BATHROOM": return new Room(RoomType.BATHROOM);
            case "HALL": return new Room(RoomType.HALL);
            case "BEDROOM": return new Room(RoomType.BEDROOM);
            case "BACKYARD": return new Room(RoomType.BACKYARD);
            default: throw new IllegalArgumentException("Unknown room type: " + type);
        }
    }
}
