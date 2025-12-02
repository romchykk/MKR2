
public class Main {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

                LoggingModule logger = new LoggingModule();
        UserInterface ui = new UserInterface();
        AuthModule auth = new AuthModule();

        manager.subscribe(logger);
        manager.subscribe(ui);
        manager.subscribe(auth);

        auth.loginUser("Roma", "1234");

        auth.loginUser("Guest", "0000");
    }
}