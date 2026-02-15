package com.example.annadaan.VendorMainBottomFragments;

import static android.content.Context.MODE_PRIVATE;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.annadaan.ApiResponse.VendorProfileModel;
import com.example.annadaan.ApiResponse.VendorProfileResponse;
import com.example.annadaan.MainActivity;
import com.example.annadaan.NgoMain;
import com.example.annadaan.R;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;
import com.example.annadaan.databinding.FragmentProfileBinding;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProfileFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ProfileFragment extends Fragment {
    Apiinterface apiinterface;
    FragmentProfileBinding binding;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public ProfileFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ProfileFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ProfileFragment newInstance(String param1, String param2) {
        ProfileFragment fragment = new ProfileFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentProfileBinding.inflate(inflater, container, false);

        SharedPreferences preferences =
                requireContext().getSharedPreferences("session", MODE_PRIVATE);

        int vendorId = preferences.getInt("vendor_id", -1);

        Retrofit retrofit = Retrofitinstance.getInstance();
        apiinterface = retrofit.create(Apiinterface.class);

        apiinterface.getVendorDashboard(vendorId).enqueue(new Callback<VendorProfileModel>() {
            @Override
            public void onResponse(Call<VendorProfileModel> call, Response<VendorProfileModel> response) {
                if(response!=null && "success".equals(response.body().getStatus())){
                    VendorProfileResponse data=response.body().getData();
                    binding.vendorname.setText(data.getVendorName());
                    binding.businessname.setText(data.getBusinessName());
                    binding.email1.setText(data.getEmail());
                    binding.contact.setText(data.getPhone());

                    binding.foodpostednums.setText(
                            String.valueOf(data.getTotalFood()));
                    binding.foodpendingnums.setText(
                            String.valueOf(data.getPendingFood()));
                    binding.foodacceptednums.setText(
                            String.valueOf(data.getAcceptedFood()));
                }
            }

            @Override
            public void onFailure(Call<VendorProfileModel> call, Throwable throwable) {
                Toast.makeText(getContext(), throwable.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        binding.logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                new AlertDialog.Builder(getContext()).setTitle("Log out").setMessage("Are you sure you want to log out").setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        SharedPreferences sp = getContext().getSharedPreferences("session", MODE_PRIVATE);
                        sp.edit().clear().apply();
                        Intent intent=new Intent(getContext(), MainActivity.class);
                        startActivity(intent);

                    }
                }).setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
dialog.dismiss();
                    }
                }).show();


            }
        });

        return binding.getRoot();
    }


}