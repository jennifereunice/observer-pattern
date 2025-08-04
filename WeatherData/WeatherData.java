import java.util.List;
import java.util.ArrayList;

public class WeatherData implements Subject{

private List<Observer> observers;
private float temperature;
private float pressure;
private float humidity;

public WeatherData(){
observers=new ArrayList<Observer>();
}


public void RegisterObserver(Observer ob)
{

observers.add(ob);
}

public void RemoveObserver(Observer ob)
{
observers.remove(ob);
}

public void Notify(){
for(Observer ob : observers)
{
ob.Update(temperature,pressure,humidity);
}
}

public void MeasurementsChanged(float temperature,float pressure,float humidity){
this.temperature=temperature;
this.pressure=pressure;
this.humidity=humidity;

Notify();

}
}


