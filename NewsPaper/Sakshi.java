public class Sakshi implements Observer{
String message;
public Sakshi(Subject sb)
{
sb.RegisterObserver(this);
}

public void Update(String m)
{
message=m;
Display();
}
public void Display(){
System.out.println("the new message from newletter is "+message+ " Sakshi Paper");
}
}