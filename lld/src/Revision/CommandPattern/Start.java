package Revision.CommandPattern;

import java.util.Stack;

public class Start {
    private Command command;
    private Stack<Command> commandHistory = new Stack<>();   // For undo support

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
        commandHistory.push(command);   // Log for undo
    }

    public void pressUndo() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop();
            System.out.print("↩️ Undoing → ");
            lastCommand.undo();
        } else {
            System.out.println("⚠️ Nothing to undo!");
        }
    }

}

