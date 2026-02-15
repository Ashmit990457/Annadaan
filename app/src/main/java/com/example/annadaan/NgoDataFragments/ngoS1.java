package com.example.annadaan.NgoDataFragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.annadaan.CreateAccountActivity;
import com.example.annadaan.CreateAccountActivity2;
import com.example.annadaan.R;
import com.example.annadaan.SignIn;
import com.example.annadaan.databinding.FragmentNgoS1Binding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ngoS1#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ngoS1 extends Fragment {

    FragmentNgoS1Binding binding;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public ngoS1() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ngoS1.
     */
    // TODO: Rename and change types and number of parameters
    public static ngoS1 newInstance(String param1, String param2) {
        ngoS1 fragment = new ngoS1();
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
        binding= FragmentNgoS1Binding.inflate(getLayoutInflater(), container, false);

        binding.signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getContext(), SignIn.class);
                startActivity(intent);
                requireActivity().finish();
            }
        });

        binding.next.setOnClickListener(v -> {

            String name = binding.name.getText().toString().trim();
            String email = binding.email.getText().toString().trim();
            String phone = binding.phonenumber.getText().toString().trim();
            String password = binding.password.getText().toString().trim();
            String accounttype = binding.accounttype.getText().toString().trim();

            // VALIDATION
            if (name.isEmpty()) {
                binding.name.setError("Name required");
                binding.name.requestFocus();
                return;
            }

            if (email.isEmpty()) {
                binding.email.setError("Email required");
                binding.email.requestFocus();
                return;
            }

            if (phone.isEmpty()) {
                binding.phonenumber.setError("Phone number required");
                binding.phonenumber.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                binding.password.setError("Password required");
                binding.password.requestFocus();
                return;
            }

            if (accounttype.isEmpty()) {
                binding.accounttype.setError("Account type required");
                binding.accounttype.requestFocus();
                return;
            }

            // ALL VALUES VALID → SAVE DATA
            Bundle bundle = new Bundle();
            bundle.putString("name", name);
            bundle.putString("email", email);
            bundle.putString("phone", phone);
            bundle.putString("password", password);
            bundle.putString("accounttype", accounttype);


            // SAVE bundle in Activity
            CreateAccountActivity2 activity =
                    (CreateAccountActivity2) requireActivity();
            activity.bundle.putAll(bundle);



            // MOVE TO STEP 2 USING VIEWPAGER
            androidx.viewpager.widget.ViewPager viewPager =
                    requireActivity().findViewById(R.id.viewPager2);

            viewPager.setCurrentItem(1, true); // Step2Fragment
        });


        return binding.getRoot();
    }
}