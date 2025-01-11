package com.example.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.app.domain.Stock;

import java.util.List;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.StockViewHolder> {

    private final List<Stock> stocks;
    private final OnStockClickListener listener;

    public List<Stock> getStocks() {
        return this.stocks;
    }

    public interface OnStockClickListener {
        void onStockClick(Stock stock);
    }

    public StockAdapter(List<Stock> stocks, OnStockClickListener listener) {
        this.stocks = stocks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new StockViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        Stock stock = stocks.get(position);
        holder.bind(stock, listener);
    }


    @Override
    public int getItemCount() {
        return stocks.size();
    }

    static class StockViewHolder extends RecyclerView.ViewHolder {
        private final TextView nameTextView;
        private final TextView priceTextView;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(android.R.id.text1);
            priceTextView = itemView.findViewById(android.R.id.text2);
        }

        public void bind(final Stock stock, final OnStockClickListener listener) {
            nameTextView.setText(stock.getName());
            priceTextView.setText("$" + stock.getPrice());
            itemView.setOnClickListener(v -> listener.onStockClick(stock));
        }
    }
}
