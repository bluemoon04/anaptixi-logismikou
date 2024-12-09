import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class InvestorTest {
    @Test
    public void transactionTest(){
        investor Paul = new investor();
        Assertions.assertEquals(6.78 *3,Newportofolio.totalvalue);
    }
}
