// Name: Ernestina Opoku
// Student ID: 22483309
// Question 1: Encapsulation Test

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("=== Valid deposit ===");
        System.out.println("Deposit 1500.00: " + ama.deposit(1500.0));

        System.out.println("=== Invalid deposit (negative) ===");
        System.out.println("Deposit -200.00: " + ama.deposit(-200.0));
        System.out.println("Deposit 0.00: " + ama.deposit(0.0));

        System.out.println("=== Withdrawal with wrong PIN ===");
        System.out.println("Withdraw 100 with PIN 9999: " + ama.withdraw(100.0, "9999"));

        System.out.println("=== Successful withdrawal ===");
        System.out.println("Withdraw 200 with PIN 1234: " + ama.withdraw(200.0, "1234"));

        System.out.println("=== Transfer between wallets ===");
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300.0, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 50.0, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 50.0, "1234"));

        System.out.println("=== Withdrawal larger than balance ===");
        System.out.println("Withdraw 999999 with PIN 1234: " + ama.withdraw(999999.0, "1234"));

        System.out.println("=== Withdrawal that breaks daily limit ===");
        System.out.println("Deposit 6000 first: " + ama.deposit(6000.0));
        System.out.println("Withdraw 4500 with PIN 1234: " + ama.withdraw(4500.0, "1234"));
        System.out.println("Withdraw 100 more (would exceed limit): " + ama.withdraw(100.0, "1234"));

        System.out.println("=== PIN change ===");
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN with bad new PIN (length): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN correctly: " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw using new PIN: " + ama.withdraw(50.0, "5678"));
        System.out.println("Withdraw using old PIN: " + ama.withdraw(50.0, "1234"));

        System.out.println("=== Invalid phone number caught ===");
        try {
            new MoMoWallet("Bad", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad2", "02345678901", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad3", "0241234567", "12ab");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("=== Final wallets ===");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}
