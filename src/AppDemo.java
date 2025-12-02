public class AppDemo {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

        LoggingModule logger = new LoggingModule();
        UserInterface ui = new UserInterface();

        // Підписка
        manager.subscribe("LOGIN", logger);
        manager.subscribe("LOGIN", ui);
        manager.subscribe("LOGOUT", logger);
        manager.subscribe("ERROR", logger);
        manager.subscribe("ERROR", ui);

        // Робота системи
        AuthModule auth = new AuthModule();

        auth.loginUser("IO-42 Влад");
        auth.logoutUser("IO-42 Влад");
        auth.triggerError();
    }
}