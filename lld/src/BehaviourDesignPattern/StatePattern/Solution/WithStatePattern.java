package BehaviourDesignPattern.StatePattern.Solution;


public class WithStatePattern {
    public WithStatePattern(){
        System.out.println("This is WithStatePattern Constructor");
    }

    public void execute() {
        DirectionService service = new DirectionService((TransportationMode) new Car());
        // service.setTransportationMode(new Cycling());

        System.out.println("ETA: " + service.getETA());
        System.out.println("Direction: " + service.getDirection());

    }
}