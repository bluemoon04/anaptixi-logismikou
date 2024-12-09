import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import com.mgiandia.library;


public class signin_registerTest{
    @Test
    public void register(){
        System = new Signin_register();
        Assertions.assertTrue(register("blefeggari","louros1234","Investor",1,"than.vas2004@gmail.com"));
        Assertions.assertEquals(1,System.register.size());
    }
    @Test
    public void register_diplotipa(){
        System = new Signin_register();
        Assertions.assertTrue(register("blefeggari","louros1234","Investor",1,"than.vas2004@gmail.com"));
        Assertions.assertEquals(1,System.register.size());
        Assertions.assertFalse(register("blefeggari","louros1234","Investor",1,"than.vas2004@gmail.com"));
        Assertions.assertEquals(1,System.register.size());

    }
    @Test
    public void sighin(){
        System = new Signin_register();
        Assertions.assertTrue(register("blefeggari","louros1234","Investor",1,"than.vas2004@gmail.com"));
        Assertions.assertEquals(1,System.register.size());
        Assertions.assertTrue(sighin("blefeggari","louros1234"));
        Assertions.assertFalse(sighin("blefeggari","louros123"));
    }
}
