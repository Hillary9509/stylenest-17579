package com.example.stylenest.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.stylenest.R;
import com.example.stylenest.adapters.CategoryAdapter;
import com.example.stylenest.adapters.ProductAdapter;
import com.example.stylenest.databinding.FragmentHomeBinding;
import com.example.stylenest.models.Category;
import com.example.stylenest.models.Product;
import com.example.stylenest.utils.DataGenerator;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // High-quality professional flatlay banner (Pinterest Style)
        Glide.with(requireContext())
            .load("https://images.unsplash.com/photo-1523381235212-d73f8038fe63?w=1200&q=80")
            .placeholder(R.drawable.banner_placeholder)
            .into(binding.ivHeroBanner);

        setupCategories();
        setupNewArrivals();
        setupTrending();

        binding.btnSearchBar.setOnClickListener(v -> 
            Navigation.findNavController(v).navigate(R.id.navigation_search));

        binding.btnNotifications.setOnClickListener(v -> 
            Navigation.findNavController(v).navigate(R.id.navigation_notifications));

        binding.tvViewAllNewArrivals.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putString("category", getString(R.string.new_arrivals));
            Navigation.findNavController(v).navigate(R.id.navigation_product_list, bundle);
        });

        binding.tvViewAllTrending.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putString("category", getString(R.string.trending_now));
            Navigation.findNavController(v).navigate(R.id.navigation_product_list, bundle);
        });

        return root;
    }

    private void setupCategories() {
        List<Category> categories = new ArrayList<>();
        // Professional flatlay images specifically for each category
        categories.add(new Category("Women Wear", "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=600&q=80"));
        categories.add(new Category("Men Wear", "https://images.unsplash.com/photo-1516762689617-e1cffcef479d?w=600&q=80"));
        categories.add(new Category("Kids Wear", "https://images.unsplash.com/photo-1519234164452-4c98ad3e547e?w=600&q=80"));
        categories.add(new Category("Accessories", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=600&q=80"));
        categories.add(new Category("Shoes Wear", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=600&q=80"));
        categories.add(new Category("Jewelry", "https://images.unsplash.com/photo-1515562141207-7a88fb7ce338?w=600&q=80"));
        categories.add(new Category("Active Wear", "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=600&q=80"));
        categories.add(new Category("Jackets", "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=600&q=80"));

        CategoryAdapter adapter = new CategoryAdapter(categories);
        binding.rvCategories.setLayoutManager(new LinearLayoutManager(getContext(), RecyclerView.HORIZONTAL, false));
        binding.rvCategories.setAdapter(adapter);
    }

    private void setupNewArrivals() {
        List<Product> products = DataGenerator.generateProducts(getString(R.string.new_arrivals), 10);
        ProductAdapter adapter = new ProductAdapter(products);
        binding.rvNewArrivals.setLayoutManager(new LinearLayoutManager(getContext(), RecyclerView.HORIZONTAL, false));
        binding.rvNewArrivals.setAdapter(adapter);
    }

    private void setupTrending() {
        List<Product> products = DataGenerator.generateProducts(getString(R.string.trending_now), 10);
        ProductAdapter adapter = new ProductAdapter(products);
        binding.rvTrending.setLayoutManager(new LinearLayoutManager(getContext(), RecyclerView.HORIZONTAL, false));
        binding.rvTrending.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}