import java.util.*;
public class Portofolio {

    private  Map<stock ,Integer> Stocks;
    private double totalvalue;

    public Portofolio(){
        this.Stocks= new HashMap<>();
        this.totalvalue=0.0;
    }
    

    public void addStock(Stock stock,int quantity){
        Stocks.put(stock,Stocks.getOrDefault(stock,0)+quantity);
        recalculateTotalvalue();
    }

    public void removeStock(Stock stock, int quantity){
        if(Stocks.containsKey(stock)){
            int currentquantity=Stocks.get(stock);
            if(currentquantity>quantity){
                Stocks.put(stock, currentquantity-quantity);
            }
            else{
                Stocks.remove(stock);
            }
            recalculateTotalvalue();
        
        }
    }
    public void recalculateTotalvalue(){
        totalvalue=0.0;
        for(Map.Entry<stock,Integer>entry:Stocks.entrySet()){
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
