public class HomeDoor {
    private String name;
    private boolean isLocked;
    public HomeDoor(String name){
        this.name = name;
        this.isLocked = true;
    } 
    public void lockedDoor(){
        isLocked = true;
        System.out.println("Locked: "+name);
    }
    public void unlockedDoor(){
        isLocked = false;
        System.out.println("Unlocked: "+ name);
    }
    public void showStatus(){
        String Status = isLocked ? "Locked" : "Unlocked";
        System.out.println(name + ": "+ Status);
    }
}