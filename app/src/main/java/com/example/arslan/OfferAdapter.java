package com.example.arslan;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;
import java.util.Locale;

public class OfferAdapter extends RecyclerView.Adapter<OfferAdapter.ViewHolder> {

    private final List<Product> products;
    private final OnOfferClickListener listener;

    public interface OnOfferClickListener {
        void onProductClick(Product product);
        void onAddToCartClick(Product product);
    }

    public OfferAdapter(List<Product> products, OnOfferClickListener listener) {
        this.products = products;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_offer_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.name.setText(product.title);
        
        // Randomly assign a discount percentage for UI demo (75, 50, or 40)
        int[] discounts = {75, 50, 40};
        int discount = discounts[position % 3];
        
        double oldPrice = product.price;
        double newPrice = oldPrice * (1.0 - (discount / 100.0));

        holder.oldPrice.setText(String.format(Locale.getDefault(), "$%.2f", oldPrice));
        holder.oldPrice.setPaintFlags(holder.oldPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        
        holder.newPrice.setText(String.format(Locale.getDefault(), "$%.2f", newPrice));
        holder.badge.setText(discount + "% OFF");

        Glide.with(holder.itemView.getContext())
                .load(product.image)
                .into(holder.image);

        holder.itemView.setOnClickListener(v -> listener.onProductClick(product));
        holder.btnCart.setOnClickListener(v -> listener.onAddToCartClick(product));
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, oldPrice, newPrice, badge;
        Button btnCart;

        ViewHolder(View view) {
            super(view);
            image = view.findViewById(R.id.productImage);
            name = view.findViewById(R.id.productName);
            oldPrice = view.findViewById(R.id.productOldPrice);
            newPrice = view.findViewById(R.id.productNewPrice);
            badge = view.findViewById(R.id.tvDiscountBadge);
            btnCart = view.findViewById(R.id.btnAddToCart);
        }
    }
}