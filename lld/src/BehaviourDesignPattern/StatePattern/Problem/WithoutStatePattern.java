package BehaviourDesignPattern.StatePattern.Problem;

public class WithoutStatePattern {

    public WithoutStatePattern(){
        System.out.println("This is WithoutStatePattern Contructor");
    }

    public void execute() {
        DirectionService directionService = new DirectionService(TransportationMode.TRAIN);
        directionService.setMode(TransportationMode.CAR);

        System.out.println(directionService.getDirection());
        directionService.getETA();
    }
}