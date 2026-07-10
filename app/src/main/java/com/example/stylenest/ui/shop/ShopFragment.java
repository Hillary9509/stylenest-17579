package com.example.stylenest.ui.shop;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.stylenest.R;
import com.example.stylenest.databinding.FragmentShopBinding;
import java.util.ArrayList;
import java.util.List;

public class ShopFragment extends Fragment {

    private FragmentShopBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentShopBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        setupMainCategories();

        return root;
    }

    private void setupMainCategories() {
        List<String> mainCategories = new ArrayList<>();
        mainCategories.add(getString(R.string.women));
        mainCategories.add(getString(R.string.men));
        mainCategories.add(getString(R.string.kids));

        MainCategoryAdapter adapter = new MainCategoryAdapter(mainCategories);
        binding.rvMainCategories.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvMainCategories.setAdapter(adapter);
    }

    private static class MainCategoryAdapter extends RecyclerView.Adapter<MainCategoryAdapter.ViewHolder> {
        private final List<String> categories;

        public MainCategoryAdapter(List<String> categories) {
            this.categories = categories;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_main_category, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            String category = categories.get(position);
            holder.tvName.setText(category);
            
            String imageUrl = "";
            // High-quality professional flatlay banner URLs
            if (category.equals(holder.itemView.getContext().getString(R.string.women))) {
                imageUrl = "https://images.unsplash.com/photo-1567401893424-76b7bc3c268e?w=800&q=80";
            } else if (category.equals(holder.itemView.getContext().getString(R.string.men))) {
                imageUrl = "https://images.unsplash.com/photo-1516762689617-e1cffcef479d?w=800&q=80";
            } else if (category.equals(holder.itemView.getContext().getString(R.string.kids))) {
                imageUrl = "https://images.unsplash.com/photo-1519234164452-4c98ad3e547e?w=800&q=80";
            }

            Glide.with(holder.itemView.getContext())
                    .load(imageUrl)
                    .placeholder(R.drawable.banner_placeholder)
                    .into(holder.ivImage);

            holder.itemView.setOnClickListener(v -> {
                Bundle bundle = new Bundle();
                bundle.putString("category", category);
                Navigation.findNavController(v).navigate(R.id.navigation_product_list, bundle);
            });
        }

        @Override
        public int getItemCount() {
            return categories.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            final ImageView ivImage;
            final TextView tvName;

            ViewHolder(View itemView) {
                super(itemView);
                ivImage = itemView.findViewById(R.id.iv_main_category);
                tvName = itemView.findViewById(R.id.tv_main_category_name);
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}