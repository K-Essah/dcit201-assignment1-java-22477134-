//Kwabena Apea Essah - 22477134
//Q1

public class MomoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance = 0;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {
       this.ownerName = ownerName;

       if (phoneNumber.length() != 10 || phoneNumber.startsWith("0") == false) {
        throw new IllegalArgumentException("Invalid phone number");
       } else {
        this.phoneNumber = phoneNumber;
       }

       if (pin.length() != 4) {
        throw new IllegalArgumentException("Invalid PIN");
       } else {
        this.pin = pin; 
       }

    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        } else {
            balance += amount;
            transactionCount++;
            return true;
        }
    }

    public boolean withdraw(double amount, String pin) {
        if (pin.equals(this.pin) == false || amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        } else {            
            balance -= amount;
            withdrawnToday += amount;
            transactionCount++;
            return true;            
        }
    }

    public boolean transfer(MomoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }

        if  (withdraw(amount, pin) == false) {
            return false;
        }

        if (to.deposit(amount) == false) {
            deposit(amount);
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin.equals(this.pin) && newPin.length() == 4) {
            this.pin = newPin;
            return true;
        } else {
            return false;
        }
    }


    public String getOwnerName() {
        return ownerName;
    } 
    
    public String getPhoneNumber() {
        return phoneNumber;
    } 
    
    public double getBalance() {
        return balance;
    } 
    
    public int getTransactionCount() {
        return transactionCount;
    }
    
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    } 


    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }


}