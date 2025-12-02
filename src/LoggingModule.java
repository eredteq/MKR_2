public class LoggingModule implements EventListener {
    @Override
    public void update(String eventType, String message) {
        System.out.println("[LoggingModule]: Записано в лог подію '" + eventType + "': " + message);
    }
}