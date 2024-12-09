public class StockTransfer {
    private Investor sender;
    private Investor receiver;
    private double money;


    public StockTransfer(Investor sender, Investor receiver, double money, int assets) {
        this.sender = sender;
        this.receiver = receiver;
        this.money = money;
    }

    public void executeTransfer() {
        sender.addMoney(-money);
        receiver.addMoney(money);
    }

    public Investor getSender() {
        return sender;
    }

    public void setSender(Investor sender) {
        this.sender = sender;
    }

    public Investor getReceiver() {
        return receiver;
    }

    public void setReceiver(Investor receiver) {
        this.receiver = receiver;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    @Override
    public String toString() {
        return "StockTransfer [Sender: " + sender + ", Receiver: " + receiver + ", Money: " + money + ", Assets: " + assets + "]";
    }
}