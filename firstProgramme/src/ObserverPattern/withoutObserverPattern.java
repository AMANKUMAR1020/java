package ObserverPattern;

class DisplayDevice{
    public void showTemp(float temp){
        System.out.println("Current Temp: " + temp + " C" );
    }
}

class WeatherStation{
    private float temperature;
    private DisplayDevice displayDevice; // can be multiple such device later on

    public WeatherStation(DisplayDevice displayDevice){
        this.displayDevice = displayDevice;
    }

    public void setTemperature(float temp){
        this.temperature = temp;
    }
}

public class withoutObserverPattern {
}
