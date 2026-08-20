package s16;

/**
 * S16 - Shopping program.
 * Represents the user who owns a wallet.
 *
 * @author Nguyen Dang Khoa CE170420
 * @since 20/08/2026
 */
public class Person {

    // Stores the wallet owned by the person.
    private Wallet wallet;

    /**
     * Creates a person with a wallet.
     *
     * @param wallet user's wallet
     */
    public Person(Wallet wallet) {
        this.wallet = wallet;
    }

    /**
     * Gets the user's wallet.
     *
     * @return user's wallet
     */
    public Wallet getWallet() {
        return wallet;
    }

    /**
     * Sets the user's wallet.
     *
     * @param wallet user's wallet
     */
    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }
}