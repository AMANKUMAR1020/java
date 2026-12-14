package Revision.CommandPattern;

public class DeviceTurnOn implements Command {

    public Device device;

    public DeviceTurnOn(Device device){
        this.device = device;
    }

    @Override
    public void execute(){
        device.TurnOn();
    }

    public void undo(){

    }
}
