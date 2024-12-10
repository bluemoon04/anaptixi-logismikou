package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
public class GeneralAccountTest {
    @Test
    public void Testregister(){
        boolean falg = GeneralAccount.register("blefeggari","louros1234","Investor",1,"than.vas2004@gmail.com");
        Assertions.assertTrue(falg);
        Assertions.assertEquals(1,GeneralAccount.registerlist.size());
    }

    @Test
    public void Testsighin(){
        Assertions.assertTrue(GeneralAccount.register("blefeggari4","louros1234","Investor",4,"than.vas2004@gmail.com"));
        Assertions.assertEquals(2,GeneralAccount.registerlist.size());
        Assertions.assertTrue(GeneralAccount.registerlist.get("blefeggari4").sighin("blefeggari4","louros1234"));

    }
    @Test
    public void Testdiplotipa(){
        Assertions.assertFalse(GeneralAccount.register("blefeggari4","louros1234","Investor",4,"than.vas2004@gmail.com"));
        Assertions.assertEquals(2,GeneralAccount.registerlist.size());

    }


}