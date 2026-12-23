// Name: DZIMABI RUBY
// Student ID: 22481188
// Question 1

    public class WalletTest {
        public static void main(String[] args) {
            MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
            MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

            System.out.println("Deposit 10000: " + ama.deposit(10000));
            System.out.println("Deposit -50: " + ama.deposit(-50));
            System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
            System.out.println("Withdraw 1000: " + ama.withdraw(1000, "1234"));
            System.out.println("Transfer 500 to Kofi: " + ama.transfer(kofi, 500, "1234"));
            System.out.println("Kofi withdraws more than balance: " + kofi.withdraw(900, "4321"));
            System.out.println("Ama breaks daily limit: " + ama.withdraw(4000, "1234"));
            System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
            System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
            System.out.println("Change PIN: " + ama.changePin("1234", "5678"));
            System.out.println("Change PIN with wrong old PIN: " + ama.changePin("1234", "1111"));
            System.out.println("Change PIN to 3 digits: " + ama.changePin("5678", "111"));

            try {
                new MoMoWallet("Bad Number", "12345", "1234");
            } catch (IllegalArgumentException e) {
                System.out.println("Caught: " + e.getMessage());
            }
            try {
                new MoMoWallet("Bad PIN", "0241234567", "12");
            } catch (IllegalArgumentException e) {
                System.out.println("Caught: " + e.getMessage());
            }

            System.out.println(ama + " | transactions: " + ama.getTransactionCount());
            System.out.println(kofi + " | transactions: " + kofi.getTransactionCount());
        }
    }


