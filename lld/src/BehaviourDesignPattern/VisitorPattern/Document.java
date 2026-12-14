package BehaviourDesignPattern.VisitorPattern;

public interface Document {
    void accept(DocumentVisitor visitor);
}