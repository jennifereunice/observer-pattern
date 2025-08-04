import java.util.List;
import java.util.ArrayList;
public class NewsPaper implements Subject{
private List<Observer> observers;
private String message;
public NewsPaper(){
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
ob.Update(message);
}
}

public void NewsLetter(String m){
this.message=m;
Notify();
}

}


