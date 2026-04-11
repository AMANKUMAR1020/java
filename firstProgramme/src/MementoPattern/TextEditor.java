package MementoPattern;

public class TextEditor {
    private String content;
    public void write(String text){
        this.content = text;
    }

    //save the current state of editor
    public EditorMemento save(){
        return new EditorMemento(content);//EditorMemento(content, headline, codesnipped); // These are the part of constructor
    }

    // restore (Memento -> update the state of current content)
    public void restore(EditorMemento memento){
        content = memento.getContent();
    }
    public String getContent(){
        return content;
    }
}



// 1
//package MementoPattern;
//
//public class TextEditor {
//    private String content;
//    public void write(String text){
//        this.content = text;
//    }
//    public String getContent(){
//        return content;
//    }
//}
