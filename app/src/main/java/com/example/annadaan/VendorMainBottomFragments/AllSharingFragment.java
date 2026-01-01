package com.example.annadaan.VendorMainBottomFragments;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.annadaan.Adapters.AllsharingAdapterVendor;
import com.example.annadaan.ApiResponse.vendorallisting;
import com.example.annadaan.ApiResponse.vendorfoodpush;
import com.example.annadaan.R;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class AllSharingFragment extends Fragment {

    RecyclerView recyclerView;
    Apiinterface apiinterface;
    AllsharingAdapterVendor adapter;
    List<vendorfoodpush> foodList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_all_sharing, container, false);

        recyclerView = view.findViewById(R.id.recyler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new AllsharingAdapterVendor(getContext(), foodList);
        recyclerView.setAdapter(adapter);

        Retrofit retrofit = Retrofitinstance.getInstance();
        apiinterface = retrofit.create(Apiinterface.class);

        SharedPreferences sp =
                requireContext().getSharedPreferences("session", MODE_PRIVATE);
        int vendorId = sp.getInt("vendor_id", -1);

        apiinterface.getVendorFoodList(vendorId)
                .enqueue(new Callback<vendorallisting>() {
                    @Override
                    public void onResponse(Call<vendorallisting> call,
                                           Response<vendorallisting> response) {

                        if (!response.isSuccessful() || response.body() == null) return;

                        if ("success".equals(response.body().getStatus())) {
                            foodList.clear();
                            foodList.addAll(response.body().getData());
                            adapter.notifyDataSetChanged(); // ✅ refresh list
                        }
                    }

                    @Override
                    public void onFailure(Call<vendorallisting> call, Throwable t) {
                        // optional toast/log
                    }
                });

        return view;
    }
}
