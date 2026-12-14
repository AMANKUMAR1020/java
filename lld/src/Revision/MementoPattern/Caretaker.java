package Revision.MementoPattern;

import java.util.Stack;

public class Caretaker {
    private Stack<Momento> st = new Stack<>();

    public void push(Momento momento){
        st.push(momento);
        System.out.println("momento pushIn "+ st.peek().getHealth() + " " +st.peek().getPower());
    }

    public Momento pop(){
        if(st.isEmpty()){
            System.out.println("Stack got empty");
        }else{
            return st.pop();
        }
        return null;
    }

    public Momento top(){
        return st.isEmpty() ? null : st.peek();
    }
}
