package CommandPattern;

interface Command{
    void execute();
}
class TextEditorII {
    public void boldText(){
        System.out.println("Text has been bolded");
    }

    public void italicizedText(){
        System.out.println("Text has been italicized");
    }

    public void underlineText(){
        System.out.println("Text has been underlined");
    }

    public void changeColor(){
        System.out.println("Text has been changedColor");
    }
}

//Concrete Classes for Commands
class BoldCommand implements Command{
    private TextEditorII editor;

    public BoldCommand(TextEditorII editor){
        this.editor = editor;
    }

    @Override
    public void execute(){
        editor.boldText();
    }
}

class ChangeColor implements Command{
    private TextEditorII editor;

    public ChangeColor(TextEditorII editor){
        this.editor = editor;
    }

    @Override
    public void execute(){
        editor.changeColor();
    }
}

//Button Class
class Button{
    private Command command;

    public void setCommand(Command command){
        this.command = command;
    }

    public void click(){
        command.execute();
    }

}

public class withCommandPattern {
    public static void main(String[] args){
        TextEditorII editorII = new TextEditorII();

        //button
        // Decoupling -> One button can do any types of actions,
        // decoupled from text editor
        Button button = new Button();
        button.setCommand(new BoldCommand(editorII));
        button.setCommand(new ChangeColor(editorII));

        button.click();
    }
}
