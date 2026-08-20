package s16;

/**
 * S16 - Shopping program.
 *
 * Manages input and payment checking for the shopping program.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class ShoppingProgram {

    // Stores the validation object used for user input.
    private final Validation validation;

    /**
     * Creates a shopping program with the given validation object.
     *
     * @param validation validation object used for user input
     */
    public ShoppingProgram(Validation validation) {
        // Store the validation object for later use.
        this.validation = validation;
    }

    /**
     * Runs the shopping program.
     */
    public void run() {
        System.out.println("======= Shopping program ========");

        // Input the number of bills from 1 to 10.
        int numberOfBills = validation.inputIntInRange(
                "input number of bill: ", 1, 10);

        // Create an array to store all bill values.
        int[] bills = new int[numberOfBills];

        // Input the value of each bill.
        for (int i = 0; i < bills.length; i++) {
            bills[i] = validation.inputPositiveInt(
                    "input value of bill " + (i + 1) + ": ",
                    1000000);
        }

        // Input the amount of money available in the wallet.
        int walletAmount = validation.inputNonNegativeInt(
                "input value of wallet: ",
                10000000);

        // Create a wallet with the entered amount.
        Wallet wallet = new Wallet(walletAmount);

        // Create a person who owns the wallet.
        Person person = new Person(wallet);

        // Calculate the total value of all bills.
        int total = person.getWallet().calcTotal(bills);

        // Check whether the wallet has enough money.
        boolean canPay = person.getWallet().payMoney(total);

        // Display the total amount of all bills.
        System.out.println(
                "this is total of bill:" + total);

        // Display the payment result.
        if (canPay) {
            System.out.println(
                    "You can buy it.");
        } else {
            System.out.println(
                    "You can’t buy it.");
        }
    }
}
