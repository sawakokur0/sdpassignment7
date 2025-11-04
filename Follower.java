public class Follower implements Observer {
    private String followerName;

    public Follower(String name) {
        this.followerName = name;
    }

    @Override
    public void update(Subject subject) {
        // Check if the notification is from a UserProfile
        if (subject instanceof UserProfile) {
            UserProfile user = (UserProfile) subject;
            // Pull the data (the latest post) from the subject
            String latestPost = user.getLatestPost();
            // React to the update
            System.out.println("Hey " + followerName + "! User '" + user.getUsername() + "' just posted: \"" + latestPost + "\"");
        }
    }
}