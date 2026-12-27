//Kwabena Apea Essah - 22477134
//Q1

public class walletTest{
    public static void main( String[] args) {
        MomoWallet wallet1 = new MomoWallet("Yaw Frimpong", "0245157572", "8462");
        MomoWallet wallet2 = new MomoWallet("Kofi Adjei", "0551754158", "1122");

        //Valid and invalid deposits
        System.out.println(wallet1.deposit(1000));
        System.out.println(wallet1.deposit(-50));

        //Withdrawal with wrong PIN
        System.out.println(wallet1.withdraw(600, "1234"));

        //Successful withdrawal
        System.out.println(wallet1.withdraw(500, "8462"));

        //Transfer
        System.out.println(wallet1.transfer(wallet2, 50, "8462"));

        //Larger than balance withdrawal
        System.out.println(wallet1.withdraw(1000000, "8462"));

        //Exceeding daily limit
        System.out.println(wallet1.withdraw(4500, "8462"));

        //PIN change
        System.out.println(wallet1.changePin("8462", "7913"));

        //Invalid Phone number
        try {
            MomoWallet wallet3 = new MomoWallet("Francid Osei", "123456", "7410");
        } catch (IllegalArgumentException e) {
            System.out.println("invalid phone number");
        }

        //Printing both wallets
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}