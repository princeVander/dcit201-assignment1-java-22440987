//Name: Prince Kyei Baffour
//Student ID:22440987
//Question 1

public class WalletTest {
public static void main(String[] args) {
 MoMoWallet w1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
 MoMoWallet w2 = new MoMoWallet("Kofi Boateng", "0209876543", "5678");
 System.out.println("Valid deposit: " + w1.deposit(1200.00));
 System.out.println("Invalid deposit: " + w1.deposit(-50.00));
 

    System.out.println("Withdrawal wrong PIN: " + w1.withdraw(100.00, "0000"));
    System.out.println("Successful withdrawal: " + w1.withdraw(200.00, "1234"));
    System.out.println("Transfer between wallets: " + w1.transfer(w2, 300.00, "1234"));
    System.out.println("Withdrawal larger than balance: " + w2.withdraw(5000.00, "5678"));

    System.out.println("Deposit for limit test: " + w1.deposit(5000.00));
    System.out.println("Withdrawal breaking daily limit: " + w1.withdraw(4800.00, "1234"));
    System.out.println("PIN change: " + w1.changePin("1234", "4321"));
    try {
        MoMoWallet invalid = new MoMoWallet("Bad Phone", "12345", "1234");
    } catch (IllegalArgumentException e) {
        System.out.println("Caught invalid phone number: " + e.getMessage());
    }

        System.out.println(w1);
        System.out.println(w2);
    }
}

     