import java.util.Scanner;
public class ControlTempBright {
    private final Scanner person = new Scanner(System.in);
    private final HomeAC ac;
    private final HomeLight light;
    public ControlTempBright(HomeAC ac, HomeLight light){
        this.ac = ac;
        this.light = light;
    }
    public void setTemp(){
        System.out.println("Enter temperature: ");
        int temp = person.nextInt();
        ac.setTemp(temp);
    }
    public void setBrightnes(){
        System.out.println("Enter brightness: ");
        int brightnes = person.nextInt();
        light.setBrightnes(brightnes);
    }
}