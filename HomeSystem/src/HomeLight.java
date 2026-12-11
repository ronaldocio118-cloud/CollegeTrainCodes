public class HomeLight {
    private String name;
    private int Brightnes;
    private final int defaultBrightnes;
    private boolean isOn ;
    public HomeLight(String name){
        this.name = name;
        this.defaultBrightnes = 50;
        this.Brightnes = this.defaultBrightnes;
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
    public void setBrightnes(int brightnes){
        if(brightnes>=0 && brightnes<=100){
            this.Brightnes = brightnes;
            System.out.println(name + " brightness set to: " + brightnes + "%");
        }else{
            System.out.println("Invalid Brightness Entered: "+ brightnes + "% "+ "Initial Brightness: "+ defaultBrightnes+"%");
        }
    }
    public void showStatus(){
        String status = isOn ? "ON (Brightness: "+ Brightnes + "%)" : "OFF";
        System.out.println(name + ": "+status);
    }
}