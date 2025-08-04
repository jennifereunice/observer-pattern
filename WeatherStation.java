public class WeatherStation{
public static void main(String[] args)
{
WeatherData wd=new WeatherData();
CurrentConditionDisplay cd=new CurrentConditionDisplay(wd);
wd.MeasurementsChanged(80.5f,68.9f,28.0f);

}
}
