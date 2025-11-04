public interface Observer {
//  Called by the Subject when its state changes.
    void update(Subject subject);
}