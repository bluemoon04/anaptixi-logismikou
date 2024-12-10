package com.example;

import java.time.LocalDate;

public class ClosingStockPrice {
    private Stock stock;
    private LocalDate date;
    private double closingPrice;

    // Κατασκευαστής
    public ClosingStockPrice(Stock stock, LocalDate date, double closingPrice) {
        this.stock = stock;
        this.date = date;
        this.closingPrice = closingPrice;
    }

    // Getter για Stock
    public Stock getStock() {
        return stock;
    }


    public LocalDate getDate() {
        return date;
    }


    public double getClosingPrice() {
        return closingPrice;
    }


    public void setClosingPrice(double closingPrice) {
        if(closingPrice>=0){
            this.closingPrice = closingPrice;
        }else{
            System.out.println("You can not put negative price");
        }

    }

    public String toString() {
        return "ClosingStockPrice{" + "stock=" + stock.getName() + ", date=" + date + ", closingPrice=" + closingPrice + '}';
    }

        public void addPrice(double closingPrice){
            stock.updatePrice(closingPrice);
        }

}
