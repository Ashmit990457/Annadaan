package com.example.annadaan.VendorDataFragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.annadaan.ApiResponse.vendorpostresponse;
import com.example.annadaan.CreateAccountActivity;
import com.example.annadaan.R;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;
import com.example.annadaan.SignIn;
import com.example.annadaan.VendorMain;
import com.example.annadaan.databinding.FragmentStep3Binding;
import com.saadahmedev.popupdialog.PopupDialog;

import retrofit2.Retrofit;

public class Step3Fragment extends Fragment {

    private static final int CAMERA_REQUEST_CODE = 100;
    private static final int GALLERY_REQUEST_CODE = 101;
    private static final int FILE_REQUEST_CODE = 102;
    String name, email, phone, password, accountType;
    String address, businessName, businessDescription, websiteUrl, averageDailyFood;


    private ImageView currentSelected;
    Apiinterface apiinterface;
    private Uri image1Uri, image2Uri, image3Uri, image4Uri;

    private FragmentStep3Binding binding;

    public Step3Fragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentStep3Binding.inflate(inflater, container, false);
        binding.signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getContext(), SignIn.class);
                startActivity(intent);
                requireActivity().finish();
            }
        });


        CreateAccountActivity activity =
                (CreateAccountActivity) requireActivity();

        Bundle bundle = activity.vendorBundle;

        if (bundle != null) {
            name = bundle.getString("name", "");
            email = bundle.getString("email", "");
            phone = bundle.getString("phone", "");
            password = bundle.getString("password", "");
            accountType = bundle.getString("accounttype", "");

            address = bundle.getString("address", "");
            businessName = bundle.getString("businessname", "");
            businessDescription = bundle.getString("businessdescription", "");
            websiteUrl = bundle.getString("websiteurl", "");
            averageDailyFood = bundle.getString("averagedailyfood", "");
        }


        binding.create.setOnClickListener(v -> {

            PopupDialog.getInstance(requireContext())
                    .statusDialogBuilder()
                    .createSuccessDialog()
                    .setHeading("Created your Acoount")
                    .setDescription("Thankyou for connecting" +
                            " with Annadaan")
                    .build(Dialog::dismiss)
                    .show();


            Retrofit retrofit = Retrofitinstance.getInstance();
            apiinterface = retrofit.create(Apiinterface.class);

            String image1 = getImage1Path();
            String image2 = getImage2Path();
            String image3 = getImage3Path();
            String image4 = getImage4Path();

            apiinterface.postvendordata(
                    name,
                    email,
                    phone,
                    password,
                    accountType,
                    address,
                    businessName,
                    businessDescription,
                    websiteUrl,
                    averageDailyFood,
                    image1,
                    image2,
                    image3,
                    image4
            ).enqueue(new retrofit2.Callback<vendorpostresponse>() {
                @Override
                public void onResponse(retrofit2.Call<vendorpostresponse> call,
                                       retrofit2.Response<vendorpostresponse> response) {

                    if (response.isSuccessful() && response.body() != null) {


                        startActivity(new Intent(requireContext(), SignIn.class));



                        android.widget.Toast.makeText(
                                requireContext(),
                                response.body().getStatus()+" Your account has created",
                                android.widget.Toast.LENGTH_LONG
                        ).show();
                    } else {
                        android.widget.Toast.makeText(
                                requireContext(),
                                "Failed to save data",
                                android.widget.Toast.LENGTH_LONG
                        ).show();
                    }
                }

                @Override
                public void onFailure(retrofit2.Call<vendorpostresponse> call, Throwable t) {

                    Log.d("Except",t.getLocalizedMessage());
                    android.widget.Toast.makeText(
                            requireContext(),
                            t.getMessage(),
                            android.widget.Toast.LENGTH_LONG
                    ).show();
                }
            });
        });

        // Initialize ImageViews
        binding.image1.setOnClickListener(v -> {
            currentSelected = binding.image1;
            showFileChooserDialog();
        });
        binding.image2.setOnClickListener(v -> {
            currentSelected = binding.image2;
            showFileChooserDialog();
        });
        binding.image3.setOnClickListener(v -> {
            currentSelected = binding.image3;
            showFileChooserDialog();
        });
        binding.image4.setOnClickListener(v -> {
            currentSelected = binding.image4;
            showFileChooserDialog();
        });

        return binding.getRoot();
    }

    private void showFileChooserDialog() {
        String[] options = {"Camera", "Gallery", "Files"};
        int[] icons = {R.drawable.ic_camera, R.drawable.ic_gallery, R.drawable.ic_files};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Select Option");

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(requireContext(),
                android.R.layout.select_dialog_item, options) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView textView = view.findViewById(android.R.id.text1);
                textView.setCompoundDrawablesWithIntrinsicBounds(icons[position], 0, 0, 0);
                textView.setCompoundDrawablePadding(20);
                return view;
            }
        };

        builder.setAdapter(adapter, (dialog, which) -> {
            Intent intent;
            switch (which) {
                case 0: // Camera
                    intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                    startActivityForResult(intent, CAMERA_REQUEST_CODE);
                    break;
                case 1: // Gallery
                    intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    startActivityForResult(intent, GALLERY_REQUEST_CODE);
                    break;
                case 2: // Files
                    intent = new Intent(Intent.ACTION_GET_CONTENT);
                    intent.setType("*/*");
                    String[] mimeTypes = {"image/jpeg", "image/png", "application/pdf"};
                    intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
                    startActivityForResult(Intent.createChooser(intent, "Select File"), FILE_REQUEST_CODE);
                    break;
            }
        });

        builder.show();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == getActivity().RESULT_OK && data != null) {
            Uri selectedUri = null;

            if (requestCode == CAMERA_REQUEST_CODE) {
                if (data.getExtras() != null && data.getExtras().get("data") != null) {
                    // Get thumbnail bitmap
                    selectedUri = data.getData(); // Note: Camera may not return URI; you might need FileProvider for full-size
                }
            } else if (requestCode == GALLERY_REQUEST_CODE || requestCode == FILE_REQUEST_CODE) {
                selectedUri = data.getData();
            }

            if (selectedUri != null) {
                currentSelected.setImageURI(selectedUri);
                saveUriToVariable(selectedUri);
            }
        }
    }

    private void saveUriToVariable(Uri uri) {
        if (currentSelected == binding.image1) image1Uri = uri;
        else if (currentSelected == binding.image2) image2Uri = uri;
        else if (currentSelected == binding.image3) image3Uri = uri;
        else if (currentSelected == binding.image4) image4Uri = uri;
    }

    // Get image URIs as Strings to save in database
    public String getImage1Path() { return image1Uri != null ? image1Uri.toString() : null; }
    public String getImage2Path() { return image2Uri != null ? image2Uri.toString() : null; }
    public String getImage3Path() { return image3Uri != null ? image3Uri.toString() : null; }
    public String getImage4Path() { return image4Uri != null ? image4Uri.toString() : null; }

}
