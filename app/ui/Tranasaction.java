import java.time.*;
public class Tranasaction {
    private double amount;
    private LocalDateTime time;
    
    public Tranasaction(double amount){
        this.amount=amount;
        this.time=LocalDateTime.now();
    }

    public double getAmount(){
        return amount;
    }

    public LocalDateTime getTime(){
        return time;
    }

    public String tostring(){
        return "Transaction amount:"+amount +"in time "+ time;
    }


    
}
