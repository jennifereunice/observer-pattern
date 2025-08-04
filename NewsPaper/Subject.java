public interface Subject{

public void RegisterObserver(Observer ob);
public void RemoveObserver(Observer ob);
public void Notify();
}
