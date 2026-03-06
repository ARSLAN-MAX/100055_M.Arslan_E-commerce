package com.example.arslan;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.ViewHolder> {

    private final List<BannerItem> banners;

    public BannerAdapter(List<BannerItem> banners) {
        this.banners = banners;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_banner, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BannerItem item = banners.get(position);
        holder.tvText.setText(item.text);
        holder.tvText.setVisibility(View.VISIBLE); // Ensure text is visible

        if (item.imageRes != 0) {
            holder.ivImage.setImageResource(item.imageRes);
            holder.ivImage.setVisibility(View.VISIBLE);
        } else {
            // Fallback to ebay if no image provided
            holder.ivImage.setImageResource(R.drawable.ebay);
        }
    }

    @Override
    public int getItemCount() {
        return banners.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvText;
        ImageView ivImage;

        ViewHolder(View view) {
            super(view);
            tvText = view.findViewById(R.id.tvBannerText);
            ivImage = view.findViewById(R.id.ivBannerImage);
        }
    }

    public static class BannerItem {
        String text;
        int imageRes;

        public BannerItem(String text, int imageRes) {
            this.text = text;
            this.imageRes = imageRes;
        }
    }
}
