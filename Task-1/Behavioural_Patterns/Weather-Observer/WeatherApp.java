import java.util.*;

interface WeatherStation {
    void addObserver(WeatherObserver observer);

    void removeObserver(WeatherObserver observer);

    void notifyObservers();
}

interface WeatherObserver {
    void update(float temperature);
}

class ConcreteWeatherStation implements WeatherStation {
    private List<WeatherObserver> observers = new ArrayList<>();
    private float temperature;

    public void setTemperature(float temperature) {
        this.temperature = temperature;
        notifyObservers();
    }

    public void addObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (WeatherObserver observer : observers) {
            observer.update(temperature);
        }
    }
}

class PhoneDisplay implements WeatherObserver {
    public void update(float temperature) {
        System.out.println("Phone: Temperature is " + temperature + "°C");
    }
}

class TVDisplay implements WeatherObserver {
    public void update(float temperature) {
        System.out.println("TV: Current temperature " + temperature + "°C");
    }
}

public class WeatherApp {
    public static void main(String[] args) {
        ConcreteWeatherStation station = new ConcreteWeatherStation();

        PhoneDisplay phone = new PhoneDisplay();
        TVDisplay tv = new TVDisplay();

        station.addObserver(phone);
        station.addObserver(tv);

        System.out.println("Setting temperature to 25.5°C:");
        station.setTemperature(25.5f);

        System.out.println("Setting temperature to 30.0°C:");
        station.setTemperature(30.0f);

        System.out.println("Removing TV display and setting to 28.0°C:");
        station.removeObserver(tv);
        station.setTemperature(28.0f);
    }
}