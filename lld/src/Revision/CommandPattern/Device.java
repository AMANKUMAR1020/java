package Revision.CommandPattern;

public class Device {

    private String light;

    public Device(){
        this.light = "OFF/ON";
        System.out.println(light);
    }

    public void TurnOff(){
        this.light = "OFF";
        System.out.println(light);
    }

    public void TurnOn(){
        this.light = "ON";
        System.out.println(light);
    }
}



