package com.example.app.domain;
import java.util.*;

public class Stock {
    private String name;
    private double currentprice;
    private List<Double> latestsprices;

    public Stock(String name, double currentprice) {
        this.name = name;
        this.currentprice = currentprice;
        this.latestsprices = new ArrayList<>();
        this.latestsprices.add(currentprice);
    }

    public void updatePrice(Double newPrice) {
        this.currentprice = newPrice;
        this.latestsprices.add(currentprice);
    }

    public Double getPrice() {
        return currentprice;
    }

    public String getName() {
        return name;
    }

    public List<Double> getLatestPrices() {
        return latestsprices;
    }

    public String toString() {
        return "name of the stock: " + name + " current amount: " + currentprice;
    }
}