public class Jyothi implements Observer{
String message;
public Jyothi(Subject sb)
{
sb.RegisterObserver(this);
}

public void Update(String m)
{
message=m;
Display();
}
public void Display(){
System.out.println("the new message from newletter is "+message+ " Jyothi Paper");
}
}