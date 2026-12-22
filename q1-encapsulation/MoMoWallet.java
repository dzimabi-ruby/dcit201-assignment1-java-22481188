// Dzimabi Ruby
//22481188
// Question 1: Encapsulation
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;


    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("phoneNumber must be 10 digits starting with 0");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        balance = 0;
        withdrawnToday = 0;
        transactionCount = 0;
    }
}