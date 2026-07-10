package com.example.stylenest.ui.wishlist;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.stylenest.adapters.ProductAdapter;
import com.example.stylenest.databinding.FragmentWishlistBinding;
import com.example.stylenest.models.Product;
import com.example.stylenest.utils.DataGenerator;
import java.util.List;

public class WishlistFragment extends Fragment {

    private FragmentWishlistBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentWishlistBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupWishlist();

        return root;
    }

    private void setupWishlist() {
        List<Product> products = DataGenerator.generateProducts("Wishlist", 210);

        ProductAdapter adapter = new ProductAdapter(products);
        binding.rvWishlist.setLayoutManager(new GridLayoutManager(getContext(), 2));
        binding.rvWishlist.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}