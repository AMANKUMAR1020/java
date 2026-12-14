package Revision.CommandPattern;

import java.util.Stack;

interface Command {
    void execute();
    void undo();
}

public class CommandPattern {

    public void execute(){
        Device device = new Device();
        Command off = new DeviceTurnOff(device);
        Command on = new DeviceTurnOn(device);

        Start start = new Start();
        start.setCommand(off);
        start.pressButton();

        start.setCommand(on);
        start.pressButton();

        start.pressUndo();

    }
}


