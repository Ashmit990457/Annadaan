package com.example.annadaan.NgoDataFragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.annadaan.CreateAccountActivity;
import com.example.annadaan.CreateAccountActivity2;
import com.example.annadaan.R;
import com.example.annadaan.SignIn;
import com.example.annadaan.databinding.FragmentNgoS1Binding;
import com.example.annadaan.databinding.FragmentNgoS2Binding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ngoS2#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ngoS2 extends Fragment {
FragmentNgoS2Binding binding;
    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public ngoS2() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ngoS2.
     */
    // TODO: Rename and change types and number of parameters
    public static ngoS2 newInstance(String param1, String param2) {
        ngoS2 fragment = new ngoS2();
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
        binding=FragmentNgoS2Binding.inflate(getLayoutInflater(), container, false);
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
                String OrganizationName = binding.orgname.getText().toString().trim();
                String OrganizationDescription = binding.businessdescription.getText().toString().trim();
                String RegistrationNumber = binding.registrationnumber.getText().toString().trim();
                String capacity = binding.capacity.getText().toString().trim();
                String ServiceArea = binding.servicearea.getText().toString().trim();
                String AreaofOPeration = binding.Areaofoperation.getText().toString().trim();

// VALIDATION
                if (address.isEmpty()) {
                    binding.Address.setError("Address required");
                    binding.Address.requestFocus();
                    return;
                }

                if (OrganizationName.isEmpty()) {
                    binding.orgname.setError("Business name required");
                    binding.orgname.requestFocus();
                    return;
                }

                if (OrganizationDescription.isEmpty()) {
                    binding.businessdescription.setError("Description required");
                    binding.businessdescription.requestFocus();
                    return;
                }

                if (RegistrationNumber.isEmpty()) {
                    binding.registrationnumber.setError("Website URL required");
                    binding.registrationnumber.requestFocus();
                    return;
                }

                if (capacity.isEmpty()) {
                    binding.capacity.setError("This field is required");
                    binding.capacity.requestFocus();
                    return;
                }
                if (AreaofOPeration.isEmpty()) {
                    binding.Areaofoperation.setError("This field is required");
                    binding.Areaofoperation.requestFocus();
                    return;
                }
                if (ServiceArea.isEmpty()) {
                    binding.servicearea.setError("This field is required");
                    binding.servicearea.requestFocus();
                    return;
                }

// ALL VALUES ARE VALID → PROCEED
                Bundle bundle = new Bundle();
                bundle.putString("address", address);
                bundle.putString("orgname",OrganizationName );
                bundle.putString("orgdescription", OrganizationDescription);
                bundle.putString("Regisnumber", RegistrationNumber);
                bundle.putString("capacity", capacity);
                bundle.putString("AreaofOperation", AreaofOPeration);
                bundle.putString("ServiceArea", ServiceArea);


                CreateAccountActivity2 activity =
                        (CreateAccountActivity2) requireActivity();
                activity.bundle.putAll(bundle);

                // MOVE TO STEP 2 USING VIEWPAGER
                androidx.viewpager.widget.ViewPager viewPager =
                        requireActivity().findViewById(R.id.viewPager2);

                viewPager.setCurrentItem(2, true);
            }
        });
        return binding.getRoot();
    }
}