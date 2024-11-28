import java.util.*;
public class Portofolio {

    private  Map<stock ,Integer>aa;
    private double totalvalue;

    public Portofolio(){
        this.aa= new HashMap<>();
        this.totalvalue=0.0;
    }
    

    public void addStock(Stock stock,int quantity){
        aa.put(stock,aa.getOrDefault(stock,0)+quantity);
        recalculateTotalvalue();
    }

    public void removeStock(Stock stock, int quantity){
        if(aa.containsKey(stock)){
            int currentquantity=aa.get(stock);
            if(currentquantity>quantity){
                aa.put(stock, currentquantity-quantity);
            }
            else{
                aa.remove(stock);
            }
            recalculateTotalvalue();
        
        }
    }
    public void recalculateTotalvalue(){
        totalvalue=0.0;
        for(Map.Entry<stock,Integer>entry:aa.entrySet()){
            Stock stock =entry.getKey();
            int quantityy=entry.getValue();
            totalvalue+=stock.getprice()*quantityy;
        }
    
    }
    public Double calculateTotalValuee(){
        return totalvalue;
    }

    public String tostring(){
        return "Total value:"+ totalvalue;
    }
}
