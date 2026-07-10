package com.example.stylenest.ui.list;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.stylenest.adapters.ProductAdapter;
import com.example.stylenest.databinding.FragmentProductListBinding;
import com.example.stylenest.models.Product;
import com.example.stylenest.utils.DataGenerator;
import java.util.List;

public class ProductListFragment extends Fragment {
    private FragmentProductListBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProductListBinding.inflate(inflater, container, false);
        
        String category = "Products";
        if (getArguments() != null) {
            category = getArguments().getString("category", "Products");
        }
        
        binding.toolbar.setTitle(category);
        binding.toolbar.setNavigationOnClickListener(v -> Navigation.findNavController(v).navigateUp());
        
        List<Product> products = DataGenerator.generateProducts(category, 205);
        ProductAdapter adapter = new ProductAdapter(products);
        binding.rvProducts.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvProducts.setAdapter(adapter);
        
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}