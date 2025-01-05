package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;

public class StockTranferTest {

    @Test
    public void validTransferFromInvestorToBroker() {
        investor sender = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Broker receiver = new Broker("Alice","louros123","Broker",3,"pefto@gmail.com",0.5,100);
        sender.addMoney(400.0);
        receiver.addMoney(354.0);

        StockTransfer transfer = new StockTransfer(sender, receiver, 300.0);

        transfer.executeTransfer();

        Assert.assertEquals(100.0, sender.getWallet().getBalance(),0.001);
        Assert.assertEquals(654.0, receiver.getWallet().getBalance(),0.001);
    }

    @Test
    public void invalidTransferFromInvestorToBroker() {
        investor sender = new investor("John", "louros56778","Investor",4,"denpefto@gmail.com");
        Broker receiver = new Broker("Alice","louros123","Broker",3,"pefto@gmail.com",0.5,100);
        sender.addMoney(400.0);
        receiver.addMoney(354.0);

        StockTransfer transfer = new StockTransfer(sender, receiver, 500.0);

        transfer.executeTransfer();

        Assert.assertEquals(400.0, sender.getWallet().getBalance(),0.001);
        Assert.assertEquals(354.0, receiver.getWallet().getBalance(),0.001);
    }
}