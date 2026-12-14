package Revision.MementoPattern;


public class MementoPattern {
    public void execute(){
        Originator haloCapton = new Originator();
        Caretaker history = new Caretaker();

        haloCapton.fill(20, 2);
        Momento momento1 = haloCapton.save();
        history.push(momento1);
        System.out.println(haloCapton.getHealth() + " " +haloCapton.getPower());

        haloCapton.fill(34, 1);
        history.push(haloCapton.save());
        System.out.println(haloCapton.getHealth() + " " +haloCapton.getPower());

        haloCapton.fill(23, 5);
        Momento momento3 = haloCapton.save();
        history.push(momento3);
        System.out.println(haloCapton.getHealth() + " " +haloCapton.getPower());

        history.pop();
        haloCapton.restore(history.top());
        System.out.println(haloCapton.getHealth() + " " +haloCapton.getPower());

        haloCapton.fill(45, 7);
        history.push(haloCapton.save());
        System.out.println(haloCapton.getHealth() + " " +haloCapton.getPower());
    }
}
