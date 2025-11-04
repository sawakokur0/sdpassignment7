public interface Subject {
//  Adds an observer to the list of subscribers.
    void addObserver(Observer o);

//  Removes an observer from the list of subscribers.
    void removeObserver(Observer o);

//  Notifies all registered observers of a state change.
    void notifyObservers();
}