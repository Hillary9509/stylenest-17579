package com.example.stylenest.adapters;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.stylenest.R;
import com.example.stylenest.models.Product;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private final List<Product> products;

    public ProductAdapter(List<Product> products) {
        this.products = products;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.tvProductName.setText(product.getName());
        holder.tvProductBrand.setText(product.getBrand());
        holder.tvProductPrice.setText(product.getPrice());
        
        if (product.getImageUrl() != null) {
            Glide.with(holder.itemView.getContext())
                    .load(product.getImageUrl())
                    .placeholder(R.drawable.banner_placeholder)
                    .into(holder.ivProduct);
        } else {
            holder.ivProduct.setImageResource(product.getImageRes());
        }

        holder.itemView.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putString("name", product.getName());
            bundle.putString("brand", product.getBrand());
            bundle.putString("price", product.getPrice());
            bundle.putString("image", product.getImageUrl());
            Navigation.findNavController(v).navigate(R.id.navigation_product_details, bundle);
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivProduct;
        final TextView tvProductName;
        final TextView tvProductBrand;
        final TextView tvProductPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProduct = itemView.findViewById(R.id.iv_product);
            tvProductName = itemView.findViewById(R.id.tv_product_name);
            tvProductBrand = itemView.findViewById(R.id.tv_product_brand);
            tvProductPrice = itemView.findViewById(R.id.tv_product_price);
        }
    }
}