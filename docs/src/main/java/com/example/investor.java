package com.example;

public class investor extends GeneralAccount {
    private Wallet wallet;
    private Portofolio portofolio;

    public investor(String username, String password, String type, int id, String mail) {
        super(username, password, type, id, mail);
        this.portofolio = new Portofolio();
        this.wallet = new Wallet();
    }

    public Portofolio getPortofolio() {
        return portofolio;
    }

    /**
     * Εκτελεί μια συναλλαγή, αγορά ή πώληση μετοχών.
     *
     * @param transaction Το αντικείμενο συναλλαγής που περιλαμβάνει τη μετοχή, την ποσότητα και τον τύπο.
     */
    public void executeTransaction(Transaction transaction) {
        String type = transaction.getTransactionType();
        Stock stock = transaction.getStock();
        int quantity = transaction.getQuantity();

        if (type.equalsIgnoreCase("BUY")) {
            portofolio.addStock(transaction); // Χρήση της μεθόδου addStock που διαχειρίζεται συναλλαγές τύπου BUY
            System.out.println("Bought " + quantity + " shares of " + stock.getName() + ".");
        } else if (type.equalsIgnoreCase("SELL")) {
            portofolio.removeStock(transaction); // Χρήση της μεθόδου removeStock που διαχειρίζεται συναλλαγές τύπου SELL
            System.out.println("Sold " + quantity + " shares of " + stock.getName() + ".");
        } else {
            System.out.println("Invalid transaction type. Must be 'BUY' or 'SELL'.");
        }
    }

    /**
     * Προσθέτει χρήματα στο πορτοφόλι.
     *
     * @param amount Το ποσό που κατατίθεται.
     */
    public void addMoney(double amount) {
        wallet.deposit(amount);
    }

    /**
     * Αφαιρεί χρήματα από το πορτοφόλι.
     *
     * @param amount Το ποσό που αφαιρείται.
     */
    public void withdrawMoney(double amount) {
        wallet.withdraw(amount);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}