package com.example.annadaan.NgoMainBottomFragments;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.annadaan.Adapters.NgoAllAcceptedAdapter;
import com.example.annadaan.ApiResponse.AcceptedFoodNgoModel;
import com.example.annadaan.ApiResponse.AcceptedFoodNgoResponse;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;
import com.example.annadaan.databinding.FragmentNgoAllAcceptedBinding;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NgoAllAccepted extends Fragment {

    private FragmentNgoAllAcceptedBinding binding;
    private Apiinterface apiinterface;
    private NgoAllAcceptedAdapter adapter;
    private List<AcceptedFoodNgoModel> list = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentNgoAllAcceptedBinding.inflate(inflater, container, false);

        binding.recyler.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new NgoAllAcceptedAdapter(getContext(), list);
        binding.recyler.setAdapter(adapter);

        SharedPreferences sp = requireContext().getSharedPreferences("session", MODE_PRIVATE);
        int ngo_id = sp.getInt("ngo_id", -1);


        apiinterface = Retrofitinstance.getInstance().create(Apiinterface.class);


        loadAcceptedFood(ngo_id);

        return binding.getRoot();
    }

    private void loadAcceptedFood(int ngo_id) {

        apiinterface.getNgoAcceptedFood(ngo_id).enqueue(new Callback<AcceptedFoodNgoResponse>() {

            @Override
            public void onResponse(Call<AcceptedFoodNgoResponse> call,
                                   Response<AcceptedFoodNgoResponse> response) {

                if (response.body() != null &&
                        "success".equals(response.body().getStatus())) {

                    list.clear();   // IMPORTANT
                    list.addAll(response.body().getData());
                    adapter.notifyDataSetChanged();

                } else {
                    Toast.makeText(getContext(),
                            "No data found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<AcceptedFoodNgoResponse> call, Throwable t) {
                Toast.makeText(getContext(),
                        "Something went wrong", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
