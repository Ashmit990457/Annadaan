package com.example.annadaan.VendorDataFragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.annadaan.CreateAccountActivity;
import com.example.annadaan.R;
import com.example.annadaan.SignIn;
import com.example.annadaan.databinding.FragmentStep2Binding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link Step2Fragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class Step2Fragment extends Fragment {
    FragmentStep2Binding binding;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public Step2Fragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment Step2Fragment.
     */
    // TODO: Rename and change types and number of parameters
    public static Step2Fragment newInstance(String param1, String param2) {
        Step2Fragment fragment = new Step2Fragment();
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
        // Inflate the layout for this fragment
        binding= FragmentStep2Binding.inflate(inflater, container, false);
        binding.signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getContext(), SignIn.class);
                startActivity(intent);
                requireActivity().finish();
            }
        });


        binding.next.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {
             String address = binding.Address.getText().toString().trim();
             String businessName = binding.businessname.getText().toString().trim();
             String businessDescription = binding.businessdescription.getText().toString().trim();
             String websiteUrl = binding.websiteurl.getText().toString().trim();
             String averageDailyFood = binding.Averagedailyfood.getText().toString().trim();

// VALIDATION
             if (address.isEmpty()) {
                 binding.Address.setError("Address required");
                 binding.Address.requestFocus();
                 return;
             }

             if (businessName.isEmpty()) {
                 binding.businessname.setError("Business name required");
                 binding.businessname.requestFocus();
                 return;
             }

             if (businessDescription.isEmpty()) {
                 binding.businessdescription.setError("Description required");
                 binding.businessdescription.requestFocus();
                 return;
             }

             if (websiteUrl.isEmpty()) {
                 binding.websiteurl.setError("Website URL required");
                 binding.websiteurl.requestFocus();
                 return;
             }

             if (averageDailyFood.isEmpty()) {
                 binding.Averagedailyfood.setError("This field is required");
                 binding.Averagedailyfood.requestFocus();
                 return;
             }

// ALL VALUES ARE VALID → PROCEED
             Bundle bundle = new Bundle();
             bundle.putString("address", address);
             bundle.putString("businessname", businessName);
             bundle.putString("businessdescription", businessDescription);
             bundle.putString("websiteurl", websiteUrl);
             bundle.putString("averagedailyfood", averageDailyFood);


             CreateAccountActivity activity =
                     (CreateAccountActivity) requireActivity();
             activity.vendorBundle.putAll(bundle);

             // MOVE TO STEP 2 USING VIEWPAGER
             androidx.viewpager.widget.ViewPager viewPager =
                     requireActivity().findViewById(R.id.viewPager2);

             viewPager.setCurrentItem(2, true);
         }
     });

        return binding.getRoot();
    }
}