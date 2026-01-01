package com.example.annadaan.NgoMainBottomFragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.annadaan.Adapters.NgohomeAdapter;
import com.example.annadaan.ApiResponse.vendorallisting;
import com.example.annadaan.ApiResponse.vendorfoodpush;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;
import com.example.annadaan.databinding.FragmentNgohomeBinding;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class Ngohome extends Fragment {

    FragmentNgohomeBinding binding;
    Apiinterface apiinterface;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentNgohomeBinding.inflate(inflater, container, false);

        Retrofit retrofit = Retrofitinstance.getInstance();
        apiinterface = retrofit.create(Apiinterface.class);

        loadPendingFood();

        return binding.getRoot();
    }

    private void loadPendingFood() {
        apiinterface.getPendingFood().enqueue(new Callback<vendorallisting>() {
            @Override
            public void onResponse(Call<vendorallisting> call, Response<vendorallisting> response) {

                if (response.isSuccessful() && response.body() != null) {

                    if ("success".equals(response.body().getStatus())) {
                        initializeRecycler(response.body().getData());
                    }
                }
            }

            @Override
            public void onFailure(Call<vendorallisting> call, Throwable t) {
                // Optional: show error UI / toast
            }
        });
    }

    private void initializeRecycler(List<vendorfoodpush> data) {

        LinearLayoutManager layoutManager =
                new LinearLayoutManager(getContext());

        binding.recyler.setLayoutManager(layoutManager);

        NgohomeAdapter adapter =
                new NgohomeAdapter(data, getContext());

        binding.recyler.setAdapter(adapter);
    }
}
