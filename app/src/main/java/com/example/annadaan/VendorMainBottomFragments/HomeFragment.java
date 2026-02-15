package com.example.annadaan.VendorMainBottomFragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.annadaan.Adapters.vendorhomeAdapter;
import com.example.annadaan.ApiResponse.AcceptedFoodDataArray;
import com.example.annadaan.ApiResponse.AcceptedFoodModel;
import com.example.annadaan.R;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;
import com.example.annadaan.databinding.FragmentHomeBinding;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class HomeFragment extends Fragment {
    FragmentHomeBinding binding;

    Apiinterface apiinterface;

    vendorhomeAdapter adapter;
    List<AcceptedFoodModel> foodList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(getLayoutInflater(), container, false);


      binding.recyler1.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new vendorhomeAdapter(foodList, getContext());
        binding.recyler1.setAdapter(adapter);

        Retrofit retrofit = Retrofitinstance.getInstance();
        apiinterface = retrofit.create(Apiinterface.class);

        apiinterface.getAcceptedfood().enqueue(new Callback<AcceptedFoodDataArray>() {
            @Override
            public void onResponse(Call<AcceptedFoodDataArray> call,
                                   Response<AcceptedFoodDataArray> response) {

                if (response.isSuccessful()
                        && response.body() != null
                        && "success".equals(response.body().getStatus())) {
                    Log.d("API_RESPONSE", "Size: " + response.body().getData().size());

                    foodList.clear();
                    foodList.addAll(response.body().getData());
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<AcceptedFoodDataArray> call, Throwable t) {
          Log.d("ApiRespnse",t.getLocalizedMessage());
            }
        });

        return binding.getRoot();
    }
}
