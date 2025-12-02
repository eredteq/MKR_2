public class AuthModule {
    private EventManager eventManager;

    public AuthModule() {
        this.eventManager = EventManager.getInstance();
    }

    public void loginUser(String username) {
        System.out.println("\n--- AuthModule: Користувач " + username + " намагається увійти... ---");
        eventManager.notify("LOGIN", "Користувач " + username + " успішно авторизувався.");
    }

    public void logoutUser(String username) {
        System.out.println("\n--- AuthModule: Користувач " + username + " виходить... ---");
        eventManager.notify("LOGOUT", "Користувач " + username + " вийшов із системи.");
    }

    public void triggerError() {
        System.out.println("\n--- AuthModule: Виявлено спробу злому... ---");
        eventManager.notify("ERROR", "Спроба несанкціонованого доступу!");
    }
}