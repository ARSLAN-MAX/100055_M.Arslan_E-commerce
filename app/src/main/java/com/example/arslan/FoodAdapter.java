package com.example.arslan;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.ViewHolder> {

    private final List<FoodItem> items;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(FoodItem item);
    }

    public FoodAdapter(List<FoodItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_food, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FoodItem item = items.get(position);
        holder.name.setText(item.name);
        holder.calories.setText(String.format("%.0f kcal / 100g", item.calories));
        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, calories;

        ViewHolder(View view) {
            super(view);
            name = view.findViewById(R.id.itemName);
            calories = view.findViewById(R.id.itemCalories);
        }
    }

    public static class FoodItem {
        public String name;
        public double calories;
        public double protein;
        public double fat;

        public FoodItem(String name, double calories, double protein, double fat) {
            this.name = name;
            this.calories = calories;
            this.protein = protein;
            this.fat = fat;
        }
    }
}