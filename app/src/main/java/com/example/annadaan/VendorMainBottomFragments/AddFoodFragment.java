package com.example.annadaan.VendorMainBottomFragments;

import static android.content.Context.MODE_PRIVATE;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.example.annadaan.ApiResponse.vendorfoodpush;
import com.example.annadaan.R;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;
import com.example.annadaan.databinding.FragmentAddFoodBinding;

import java.io.ByteArrayOutputStream;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddFoodFragment extends Fragment {

    private static final int CAMERA_REQUEST_CODE = 100;
    private static final int GALLERY_REQUEST_CODE = 101;
    private static final int FILE_REQUEST_CODE = 102;

    private Uri image1Uri;
    FragmentAddFoodBinding binding;
    Apiinterface apiinterface;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentAddFoodBinding.inflate(inflater, container, false);

        binding.image1.setOnClickListener(v -> showFileChooserDialog());

        binding.addfood.setOnClickListener(v -> addFood());

        return binding.getRoot();
    }

    private void addFood() {

        // ✅ VALIDATION
        if (binding.name.getText().toString().trim().isEmpty()) {
            binding.name.setError("Required");
            return;
        }
        if (binding.address.getText().toString().trim().isEmpty()) {
            binding.address.setError("Required");
            return;
        }
        if (binding.quantity.getText().toString().trim().isEmpty()) {
            binding.quantity.setError("Required");
            return;
        }
        if (binding.expirytime.getText().toString().trim().isEmpty()) {
            binding.expirytime.setError("Required");
            return;
        }
        if (binding.phone.getText().toString().trim().isEmpty()) {
            binding.phone.setError("Required");
            return;
        }

        SharedPreferences sp = requireContext().getSharedPreferences("session", MODE_PRIVATE);
        int vendorId = sp.getInt("vendor_id", -1);

        if (vendorId == -1) {
            Toast.makeText(getContext(), "Session expired", Toast.LENGTH_SHORT).show();
            return;
        }

        apiinterface = Retrofitinstance.getInstance().create(Apiinterface.class);

        apiinterface.Vendorfoodpush(
                vendorId,
                binding.name.getText().toString(),
                binding.phone.getText().toString(),
                binding.quantity.getText().toString(),
                image1Uri != null ? image1Uri.toString() : "",
                binding.expirytime.getText().toString(),
                binding.address.getText().toString()
        ).enqueue(new Callback<vendorfoodpush>() {
            @Override
            public void onResponse(Call<vendorfoodpush> call, Response<vendorfoodpush> response) {
                if (response.isSuccessful()
                        && response.body() != null
                        && "success".equals(response.body().getStatus())) {

                    Toast.makeText(getContext(),
                            "Food added successfully",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(),
                            "Failed to add food",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<vendorfoodpush> call, Throwable t) {
                Toast.makeText(getContext(),
                        t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    private void showFileChooserDialog() {

        String[] options = {"Camera", "Gallery", "Files"};
        int[] icons = {R.drawable.ic_camera, R.drawable.ic_gallery, R.drawable.ic_files};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Select Image");

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                requireContext(),
                android.R.layout.select_dialog_item,
                options) {

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView tv = view.findViewById(android.R.id.text1);
                tv.setCompoundDrawablesWithIntrinsicBounds(icons[position], 0, 0, 0);
                tv.setCompoundDrawablePadding(20);
                return view;
            }
        };

        builder.setAdapter(adapter, (dialog, which) -> {
            Intent intent;
            if (which == 0) {
                intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, CAMERA_REQUEST_CODE);
            } else if (which == 1) {
                intent = new Intent(Intent.ACTION_PICK,
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivityForResult(intent, GALLERY_REQUEST_CODE);
            } else {
                intent = new Intent(Intent.ACTION_GET_CONTENT);
                intent.setType("image/*");
                startActivityForResult(intent, FILE_REQUEST_CODE);
            }
        });

        builder.show();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != requireActivity().RESULT_OK || data == null) return;

        if (requestCode == GALLERY_REQUEST_CODE || requestCode == FILE_REQUEST_CODE) {
            image1Uri = data.getData();
            binding.image1.setImageURI(image1Uri);
        }

        if (requestCode == CAMERA_REQUEST_CODE && data.getExtras() != null) {
            Bitmap bitmap = (Bitmap) data.getExtras().get("data");
            image1Uri = getImageUri(bitmap);
            binding.image1.setImageURI(image1Uri);
        }
    }

    private Uri getImageUri(Bitmap bitmap) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
        String path = MediaStore.Images.Media.insertImage(
                requireActivity().getContentResolver(),
                bitmap,
                "FoodImage",
                null
        );
        return Uri.parse(path);
    }
}
