import java.util.ArrayList;
import java.util.List;

public class UserProfile implements Subject {
    // List of followers
    private List<Observer> followers = new ArrayList<>();
    // List of posts (the state)
    private List<String> posts = new ArrayList<>();

    private String username;

    public UserProfile(String username) {
        this.username = username;
    }

    public String getUsername() {
        return this.username;
    }

//  Retrieves the most recent post.
//  Observers will call this method to get the data.
    public String getLatestPost() {
        if (posts.isEmpty()) {
            return null;
        }
        // Return the last post in the list
        return posts.get(posts.size() - 1);
    }

//  This is the method that changes the state of the Subject.
//  After adding a post, it notifies all observers.
    public void addPost(String postMessage) {
        posts.add(postMessage);

        // Print a log to the console for clarity

        System.out.println("\nNew post from " + username + ": \"" + postMessage + "\"");
        // Notify all followers
        notifyObservers();
    }

    @Override
    public void addObserver(Observer o) {
        // Add a new follower
        followers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        // Remove a follower
        followers.remove(o);
    }

    @Override
    public void notifyObservers() {
        // Loop through all followers and call their update method
        for (Observer follower : followers) {
            // We pass 'this' (the subject itself) as context
            follower.update(this);
        }
    }
}