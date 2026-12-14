package Revision.CommandPattern;


public class DeviceTurnOff implements Command {
    public Device device;

    public DeviceTurnOff(Device device){
        this.device = device;
    }

    @Override
    public void execute(){
        device.TurnOff();
    }
    public void undo(){

    }

}
