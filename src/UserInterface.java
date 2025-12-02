public class UserInterface implements EventListener {
    @Override
    public void update(String eventType, String message) {
        if (eventType.equals("LOGIN")) {
            System.out.println("[UserInterface]: Ласкаво просимо! (Отримано: " + message + ")");
        } else if (eventType.equals("ERROR")) {
            System.out.println("[UserInterface]: УВАГА! Сталася помилка: " + message);
        }
    }
}