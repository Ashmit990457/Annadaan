package com.example.annadaan.Adapters;

import static android.content.Context.MODE_PRIVATE;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.annadaan.ApiResponse.CommonResponse;
import com.example.annadaan.ApiResponse.vendorallisting;
import com.example.annadaan.ApiResponse.vendorfoodpush;
import com.example.annadaan.R;
import com.example.annadaan.Retrofitinstance.Apiinterface;
import com.example.annadaan.Retrofitinstance.Retrofitinstance;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class NgohomeAdapter extends RecyclerView.Adapter<NgohomeAdapter.ViewHolder> {

    private List<vendorfoodpush> list;
    private Context context;
    private Apiinterface api;

    public NgohomeAdapter(List<vendorfoodpush> list, Context context) {
        this.list = list;
        this.context = context;
        Retrofit retrofit = Retrofitinstance.getInstance();
        api = retrofit.create(Apiinterface.class);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.ngo_home_recyler, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        vendorfoodpush item = list.get(position);

        holder.vendorname.setText(item.getVendorName());
        holder.foodname.setText(item.getFood_name());
        holder.quantity.setText(item.getQuantity());
        holder.expirydate.setText(item.getExpiry_datetime());
        holder.timstamp.setText(item.getCreated_at());
        holder.contact.setText(item.getPhone_number());
        holder.address.setText(item.getPickup_address());

        // ACCEPT
        holder.accept.setOnClickListener(v -> showAcceptDialog(item, position));

        // REJECT

    }

    private void showAcceptDialog(vendorfoodpush item, int position) {

        new AlertDialog.Builder(context)
                .setTitle("Confirm")
                .setMessage("Do you want to accept this food?")
                .setPositiveButton("Yes", (dialog, which) -> acceptFood(item, position))
                .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void acceptFood(vendorfoodpush item, int position) {

        SharedPreferences sp =
                context.getSharedPreferences("session", MODE_PRIVATE);
        int ngoId = sp.getInt("ngo_id", -1);

        api.updatestatus(item.getFood_id(), "accepted")
                .enqueue(new Callback<CommonResponse>() {
                    @Override
                    public void onResponse(Call<CommonResponse> call,
                                           Response<CommonResponse> response) {

                        if (response.body() != null &&
                                "success".equals(response.body().getStatus())) {

                            api.ngoacceptedfood(item.getFood_id(), ngoId)
                                    .enqueue(new Callback<CommonResponse>() {
                                        @Override
                                        public void onResponse(Call<CommonResponse> call,
                                                               Response<CommonResponse> response) {

                                            Toast.makeText(context,
                                                    "Food Accepted",
                                                    Toast.LENGTH_SHORT).show();

                                            list.remove(position);
                                            notifyItemRemoved(position);
                                        }

                                        @Override
                                        public void onFailure(Call<CommonResponse> call, Throwable t) {
                                            Toast.makeText(context,
                                                    "Accept failed",
                                                    Toast.LENGTH_SHORT).show();
                                        }
                                    });
                        }
                    }

                    @Override
                    public void onFailure(Call<CommonResponse> call, Throwable t) {
                        Toast.makeText(context,
                                "Error updating status",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }



    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView vendorname, foodname, quantity, contact, address, timstamp, expirydate;
        ImageView foodimages;
        Button accept;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            vendorname = itemView.findViewById(R.id.vendorname);
            foodname = itemView.findViewById(R.id.foodname);
            quantity = itemView.findViewById(R.id.quantity3);
            address = itemView.findViewById(R.id.pickupaddress);
            contact = itemView.findViewById(R.id.contact);
            timstamp = itemView.findViewById(R.id.timestamp);
            expirydate = itemView.findViewById(R.id.expirytime1);
            accept = itemView.findViewById(R.id.accept);

        }
    }
}
