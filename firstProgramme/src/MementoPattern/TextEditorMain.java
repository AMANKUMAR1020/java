package MementoPattern;

public class TextEditorMain {
    public static void main(String[] args){
        TextEditor editor = new TextEditor();
        Caretaker caretaker = new Caretaker();

        editor.write("Hello World");
        caretaker.saveState(editor);

        editor.write("Hello Everyone!");
        caretaker.saveState(editor);

        caretaker.undo(editor);

        // Problem => Undo the last Write!
        System.out.println(editor.getContent());

    }
}




// 1
//package MementoPattern;
//
//public class TextEditorMain {
//    public static void main(String[] args){
//        TextEditor editor = new TextEditor();
//        editor.write("Hello World");
//        editor.save();
//
//        // Problem => Undo the last Write!
//        System.out.println(editor.getContent());
//
//    }
//}
