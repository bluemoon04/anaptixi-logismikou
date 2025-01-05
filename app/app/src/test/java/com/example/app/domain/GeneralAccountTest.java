package com.example.app.domain;
import org.junit.Assert;
import org.junit.Test;
public class GeneralAccountTest {
    @Test
    public void Testregister(){
        boolean falg = GeneralAccount.register("blefeggari","louros1234","Investor",1,"than.vas2004@gmail.com");
        Assert.assertTrue(falg);
        Assert.assertEquals(1,GeneralAccount.registerlist.size());
    }

    @Test
    public void Testsighin(){
        Assert.assertTrue(GeneralAccount.register("blefeggari4","louros1234","Investor",4,"than.vas2004@gmail.com"));
        Assert.assertEquals(2,GeneralAccount.registerlist.size());
        Assert.assertTrue(GeneralAccount.registerlist.get("blefeggari4").sighin("blefeggari4","louros1234"));

    }
    @Test
    public void Testdiplotipa(){
        Assert.assertFalse(GeneralAccount.register("blefeggari4","louros1234","Investor",4,"than.vas2004@gmail.com"));
        Assert.assertEquals(2,GeneralAccount.registerlist.size());

    }


}