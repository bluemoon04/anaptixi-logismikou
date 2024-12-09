public class broker extends GeneralAccount {
    private Wallet wallet;
    private double CommisionRate;
    private double minimumAmount;
    private List<Investor> managedClients;

    public Broker(String username, String password, String type, int id, String mail, double commissionRate, double minimumAmount) {
        super(username, password, type, id, mail);
        this.commissionRate = commissionRate;
        this.minimumAmount = minimumAmount;
        this.managedClients = new ArrayList<>();
    }

    public void addInvestor(Investor investor) {
        if (!managedClients.contains(investor)) {
            managedClients.add(investor);
        }
    }

    public void processStockTransfer(StockTransfer stockTransfer) {
        double transactionFee = stockTransfer.getMoney() * commissionRate;
        if (transactionFee < minimumAmount) {
            transactionFee = minimumAmount;
        }
        stockTransfer.getSender().addMoney(-transactionFee);
        stockTransfer.executeTransfer();
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    public double getMinimumAmount() {
        return minimumAmount;
    }

    public void setMinimumAmount(double minimumAmount) {
        this.minimumAmount = minimumAmount;
    }

    public List<Investor> getManagedClients() {
        return managedClients;
    }

    @Override
    public String toString() {
        return super.toString() + ", Commission Rate: " + commissionRate + ", Minimum Amount: " + minimumAmount;
    }
}