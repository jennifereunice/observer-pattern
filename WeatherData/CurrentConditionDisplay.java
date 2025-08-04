
public class CurrentConditionDisplay implements Observer,Display{
private float temperature,pressure,humidity;

public CurrentConditionDisplay(Subject sub)
{
sub.RegisterObserver(this);
}

public void Update(float temp,float pres,float humid)
{
temperature=temp;
pressure=pres;
humidity=humid;
Display();
}
public void Display(){
System.out.println("the measurements are "+temperature+"   " +pressure+"  "+humidity);
}
}