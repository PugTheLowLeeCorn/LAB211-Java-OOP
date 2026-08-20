package s16;

/**
 * S16 - Shopping program.
 *
 * Represents the user's wallet and handles payment calculation.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class Wallet {

    // Stores the amount of money in the wallet.
    private int amount;

    /**
     * Creates a wallet with the given amount.
     *
     * @param amount amount of money in the wallet
     */
    public Wallet(int amount) {
        this.amount = amount;
    }

    /**
     * Gets the amount of money in the wallet.
     *
     * @return wallet amount
     */
    public int getAmount() {
        return amount;
    }

    /**
     * Sets the amount of money in the wallet.
     *
     * @param amount wallet amount
     */
    public void setAmount(int amount) {
        this.amount = amount;
    }

    /**
     * Calculates the total amount of the bills.
     *
     * @param bills array of bills
     * @return total amount of the bills
     */
    public int calcTotal(int[] bills) {
        int total = 0;

        // Add every bill value to get the total amount.
        for (int bill : bills) {
            total += bill;
        }

        return total;
    }

    /**
     * Checks whether the wallet has enough money to pay the bills.
     *
     * @param total total amount of the bills
     * @return true if the wallet is enough, otherwise false
     */
    public boolean payMoney(int total) {
        // Payment is possible when the wallet has enough money.
        return amount >= total;
    }
}
