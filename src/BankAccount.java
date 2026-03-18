class BankAccount {
    private int balance = 1000;


    public synchronized void withdraw(int amount, String userName) {
        System.out.println(userName + " próbuje wypłacić: " + amount + " zł");

        if (balance >= amount) {
            System.out.println(userName + " sprawdza stan konta: OK");
            try { Thread.sleep(100); } catch (InterruptedException e) {}
            balance -= amount;
            System.out.println(userName + " wypłacił pieniądze. Pozostało: " + balance + " zł");
        } else {
            System.out.println(userName + " - Brak środków! Stan konta: " + balance + " zł");
        }
    }
}

