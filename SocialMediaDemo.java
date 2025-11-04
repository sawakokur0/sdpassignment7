public class SocialMediaDemo {
    public static void main(String[] args) {
        // 1. Create Subjects (Users)
        UserProfile altynai = new UserProfile("Altynai");
        UserProfile alan = new UserProfile("Alan");

        // 2. Create Observers (Followers)
        Follower amina = new Follower("Amina");
        Follower david = new Follower("David");
        Follower alina = new Follower("Alina");

        // 3. Subscribe Observers to Subjects
        // Amina follows Altynai
        System.out.println("Amina subscribes to Altynai");
        altynai.addObserver(amina);

        // David follows Alan
        System.out.println("David subscribes to Alan");
        alan.addObserver(david);

        // Alina follows both Altynai and Alan
        System.out.println("Alina subscribes to Altynai and Alan");
        altynai.addObserver(alina);
        alan.addObserver(alina);

        // 4. Change state (Users publish new posts)
        // Altynai posts. Amina and Alina should be notified.
        altynai.addPost("Hello world! This is my first post.");

        // Alan posts. David and Alina should be notified.
        alan.addPost("I'm learning the Observer Pattern today. It's great!");

        // 5. Unsubscribe
        System.out.println("\nAlina unfollows Altynai");
        altynai.removeObserver(alina);

        // 6. Change state again
        // Altynai posts again. Only Amina should be notified.
        altynai.addPost("Just bought a new coffee machine.");

        // Alan posts again. David and Alina should be notified.
        alan.addPost("My code is finally working!");
    }
}