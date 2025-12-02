
class UserInterface implements EventListener {
    @Override
    public void update(String eventType, String message) {
        if (eventType.equals("LOGIN_SUCCESS")) {
            System.out.println("[UserInterface]: Ласкаво просимо! (Відображення головного меню)");
        } else if (eventType.equals("ACCESS_ERROR")) {
            System.out.println("[UserInterface]: Увага! Помилка доступу. Зверніться до адміністратора.");
        }
    }
}
