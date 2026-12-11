public class App {
    public static void main(String[] args) throws Exception {
        HomeLight Lamp = new HomeLight("Kitchen Room Light");
        HomeAC RoomAC = new HomeAC("Kitchen Room AC");
        HomeDoor DoorRoom = new HomeDoor("Kitchen Door");
        RoomFuctions Room = new RoomFuctions("Kitchen  Room", Lamp, RoomAC, DoorRoom);
        DoorRoom.unlockedDoor();
        Room.setBrightnes();
        Room.setTemp();
        Room.turnOnAll();
        Room.LastResult();
        Room.secureRoom();
        Room.LastResult();
    }
}