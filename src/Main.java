public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();


        Runnable userTask = () -> {
            String name = Thread.currentThread().getName();
            account.withdraw(700, name);
        };

        Thread user1 = new Thread(userTask, "Użytkownik A");
        Thread user2 = new Thread(userTask, "Użytkownik B");

        user1.start();
        user2.start();
    }
}