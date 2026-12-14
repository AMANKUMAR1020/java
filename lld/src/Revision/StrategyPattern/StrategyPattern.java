package Revision.StrategyPattern;

interface Source{
    public String getSource();
    public void setSource(String sourse);
}

interface Destination{
    public String getDestination();
    public void setDestination(String destination);
}

abstract class TravelMode implements Source, Destination{
    private String source;
    private String destination;

    @Override
    public String getDestination() {
        return this.destination;
    }

    @Override
    public void setDestination(String destination) {
        this.destination = destination;
    }

    @Override
    public String getSource() {
        return this.source;
    }

    @Override
    public void setSource(String source) {
        this.source = source;
    }

    public abstract void modeOfTravels(String vehicle);
}

class Car extends TravelMode{
    String vehicle;
    @Override
    public void modeOfTravels(String vehicle){
        this.vehicle = vehicle;
        System.out.println("from vehicle : " + this.vehicle + ", source : "+getSource() + ", destination:" + getDestination());
    }
}

class Train extends TravelMode{
    String vehicle;
    @Override
    public void modeOfTravels(String vehicle){
        this.vehicle = vehicle;
        System.out.println("from vehicle : " + this.vehicle + ", source : "+getSource() + ", destination:" + getDestination());
    }
}

class Bus extends TravelMode{
    String vehicle;
    @Override
    public void modeOfTravels(String vehicle){
        this.vehicle = vehicle;
        System.out.println("from vehicle : " + this.vehicle + ", source : "+getSource() + ", destination:" + getDestination());
    }
}


public class StrategyPattern {

    public void execute(){
        TravelMode travelMode = new Car();
        travelMode.setSource("Salt Lake Sector V");
        travelMode.setDestination("Seldah");

        travelMode.modeOfTravels("car");

        travelMode = new Train();
        travelMode.modeOfTravels("train");

        travelMode = new Bus();
        travelMode.modeOfTravels("bus");

    }
}
