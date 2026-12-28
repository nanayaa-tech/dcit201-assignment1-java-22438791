// Ofei Sally Asor Nana Yaa - 22438791
// Question 1 - Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Clara Agyemang", "0204446591", "7635");
        MoMoWallet wallet2 = new MoMoWallet("Ryan Nelson", "0566735542", "4191");


        System.out.println("DEPOSIT TESTS");

        System.out.println("Deposit GHS 2500: "
                + wallet1.deposit(2500));

        System.out.println("Deposit GHS 0: "
                + wallet1.deposit(0));

        System.out.println("Deposit GHS -600: "
                + wallet1.deposit(-600));

        System.out.println("Clara's balance: GHS "
                + wallet1.getBalance());


        System.out.println("\nWITHDRAWAL TESTS");

        System.out.println("Withdraw GHS 600 with correct PIN: "
                + wallet1.withdraw(600, "7635"));

        System.out.println("Withdraw with incorrect PIN: "
                + wallet1.withdraw(400, "5473"));

        System.out.println("Withdraw GHS 4000: "
                + wallet1.withdraw(4000, "7635"));

        System.out.println("Withdraw GHS 6000: "
                + wallet1.withdraw(6000, "7635"));

        System.out.println("Clara's remaining balance: GHS "
                + wallet1.getBalance());


        System.out.println("\nTRANSFER TESTS");

        System.out.println("Transfer GHS 400 to Ryan: "
                + wallet1.transfer(wallet2, 400, "7635"));

        System.out.println("Transfer with incorrect PIN: "
                + wallet1.transfer(wallet2, 350, "6543"));

        System.out.println("Transfer to own wallet: "
                + wallet1.transfer(wallet1, 50, "7635"));

        System.out.println("Clara's balance: GHS "
                + wallet1.getBalance());

        System.out.println("Ryan's balance: GHS "
                + wallet2.getBalance());


        System.out.println("\nPIN CHANGE TESTS");

        System.out.println("Change PIN from 7635 to 9141: "
                + wallet1.changePin("7635", "9141"));

        System.out.println("Change PIN using incorrect old PIN: "
                + wallet1.changePin("1232", "3098"));

        System.out.println("Change PIN to an invalid PIN: "
                + wallet1.changePin("9141", "091"));

        System.out.println("Withdraw GHS 150 using new PIN: "
                + wallet1.withdraw(150, "9141"));


        System.out.println("\nINVALID PHONE NUMBER TEST");

        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "Getrude Agyeiwaa", "3896106363", "1267");

            System.out.println("Wallet created successfully");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number rejected: "
                    + e.getMessage());
        }


        System.out.println("\nFINAL WALLET INFORMATION");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Clara's transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Ryan's transactions: "
                + wallet2.getTransactionCount());


        System.out.println("\nDAILY WITHDRAWAL LIMIT TEST");

        MoMoWallet wallet4 = new MoMoWallet(
                "Bridget Bridgeton", "0577982210", "0123");

        wallet4.deposit(6000);

        System.out.println("Withdraw GHS 4500: "
                + wallet4.withdraw(4500, "0123"));

        System.out.println("Withdraw another GHS 1000: "
                + wallet4.withdraw(1000, "0123"));

        System.out.println("Remaining balance: GHS "
                + wallet4.getBalance());

    }
}
