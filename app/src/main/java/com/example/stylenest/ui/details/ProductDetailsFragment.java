package com.example.stylenest.ui.details;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.stylenest.R;
import com.example.stylenest.adapters.ProductAdapter;
import com.example.stylenest.databinding.FragmentProductDetailsBinding;
import com.example.stylenest.models.Product;
import com.example.stylenest.utils.DataGenerator;
import java.util.List;

public class ProductDetailsFragment extends Fragment {
    private FragmentProductDetailsBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProductDetailsBinding.inflate(inflater, container, false);
        
        String name = getString(R.string.product_name);
        String price = getString(R.string.price_placeholder);
        String imageUrl = "";

        if (getArguments() != null) {
            name = getArguments().getString("name", name);
            price = getArguments().getString("price", price);
            imageUrl = getArguments().getString("image", imageUrl);
        }

        binding.tvDetailName.setText(name);
        binding.tvDetailPrice.setText(price);
        
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.banner_placeholder)
            .into(binding.ivProductDetail);

        binding.btnAddToCart.setOnClickListener(v -> 
            Toast.makeText(getContext(), R.string.added_to_cart, Toast.LENGTH_SHORT).show());

        setupSimilarProducts();
        
        return binding.getRoot();
    }

    private void setupSimilarProducts() {
        List<Product> products = DataGenerator.generateProducts("Similar", 200);
        ProductAdapter adapter = new ProductAdapter(products);
        binding.rvSimilarProducts.setLayoutManager(new LinearLayoutManager(getContext(), RecyclerView.HORIZONTAL, false));
        binding.rvSimilarProducts.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}