public class HomeAC {
    private String name;
    private int Temp; // 16 to 30
     private final int defaultTemp;
    private boolean isOn;
    public HomeAC(String name){
        this.name = name;
        this.defaultTemp = 18;
        this.Temp = this.defaultTemp;
        this.isOn = false;
    }
    public void turnOn() {
        isOn = true;
        System.out.println("Turned ON: "+name);
    }
    public void turnOff(){
        isOn = false;
        System.out.println("Turned OFF: "+name);
    }
    public void setTemp(int temp){
        if (temp>=16 && temp<=30){
            this.Temp = temp;
            System.out.println(name + " temprature set to: "+ temp + "Celisus");
        }else{
            System.out.println("Invalid temprature Entered: "+ temp +"Celisus "+ "Initial temprature: "+ defaultTemp +"Celisus");
        }
    }
    public void showStatus(){
        String Status = isOn? "ON (Temprature: "+ Temp + "Celisus)" : "OFF";
        System.out.println(name + ": "+ Status);
    }
}