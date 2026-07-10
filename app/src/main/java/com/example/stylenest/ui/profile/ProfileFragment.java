package com.example.stylenest.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.example.stylenest.R;
import com.example.stylenest.databinding.FragmentProfileBinding;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        
        setupClickListeners();
        
        return binding.getRoot();
    }

    private void setupClickListeners() {
        binding.rlProfileHeader.setOnClickListener(v -> 
            Navigation.findNavController(v).navigate(R.id.navigation_edit_profile));
        
        binding.btnOrders.setOnClickListener(v -> showToast(getString(R.string.my_orders) + " clicked"));
        binding.btnAddresses.setOnClickListener(v -> showToast(getString(R.string.shipping_addresses) + " clicked"));
        binding.btnPayments.setOnClickListener(v -> showToast(getString(R.string.payment_methods) + " clicked"));
        binding.btnSettings.setOnClickListener(v -> showToast(getString(R.string.settings) + " clicked"));
        binding.btnLogout.setOnClickListener(v -> showToast(getString(R.string.logout) + " clicked"));
    }

    private void showToast(String message) {
        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}