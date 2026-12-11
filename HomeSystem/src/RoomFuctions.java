public class RoomFuctions {
    private final String roomName;
    private final HomeLight light;
    private final HomeAC ac;
    private final HomeDoor door;
    private final ControlTempBright controls;
    public RoomFuctions(String roomName,HomeLight light, HomeAC ac, HomeDoor door){
        this.roomName = roomName;
        this.ac = ac;
        this.light = light;
        this.door = door;
        this.controls = new ControlTempBright(ac, light);
    }
    public void setTemp(){
        controls.setTemp();
    }
    public void setBrightnes(){
        controls.setBrightnes();
    }
    public void turnOnAll(){
        System.out.println("--------- Turn all devices ON in "+ roomName+ "---------");
        light.turnOn();
        ac.turnOn();
    }
    public void turnOffAll(){
        System.out.println("-------- Turn all devices OFF in "+roomName+ "----------");
        light.turnOff();
        ac.turnOff();
    }
    public void secureRoom(){
        System.out.println("-------- Securing "+roomName+ "---------");
        turnOffAll();
        door.lockedDoor();
    }
    public void LastResult(){
        System.out.println(roomName + " Status: ");
        light.showStatus();
        ac.showStatus();
        door.showStatus();
    }
}