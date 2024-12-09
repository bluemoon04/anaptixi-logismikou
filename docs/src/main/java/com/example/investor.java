import com.example.Transaction;

public class investor extends GeneralAccount {
    private Wallet wallet;
    private Portofolio portofolio;

    public investor(String username, String password, String Tyrpe, int id, String mail) {
        super(username, password, Tyrpe, id, mail);
        this.portofolio = new Portofolio();
        this.wallet = new Wallet();
    }

    public void transaction(Transaction tx) {
        wallet.withdraw(tx.getStock().getPrice() * tx.getQuantity());
        portofolio.updatePortfolio(tx);
    }

    public void addMoney(double amount) {
        wallet.deposit(amount);
    }

    public String toString() {
        return super.toString();
    }
}