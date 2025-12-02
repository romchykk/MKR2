class AuthModule implements EventListener {

    public void loginUser(String username, String password) {
        EventManager manager = EventManager.getInstance();

        if (password.equals("1234")) {
            System.out.println("\n--- Спроба входу: Успіх ---");
            System.out.println("[AuthModule]: Користувач " + username + " авторизувався.");

            manager.notify("LOGIN_SUCCESS", "Користувач " + username + " увійшов у систему");
        } else {
            System.out.println("\n--- Спроба входу: Невдача ---");
            System.out.println("[AuthModule]: Невірний пароль.");

            manager.notify("ACCESS_ERROR", "Невдала спроба входу для " + username);
        }
    }

    @Override
    public void update(String eventType, String message) {

    }
}
