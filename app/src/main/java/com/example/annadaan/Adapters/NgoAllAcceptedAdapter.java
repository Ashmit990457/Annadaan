package com.example.annadaan.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.annadaan.ApiResponse.AcceptedFoodModel;
import com.example.annadaan.ApiResponse.AcceptedFoodNgoModel;
import com.example.annadaan.R;

import java.util.List;

public class NgoAllAcceptedAdapter extends RecyclerView.Adapter<NgoAllAcceptedAdapter.viewholder> {

Context context;

    public NgoAllAcceptedAdapter(Context context, List<AcceptedFoodNgoModel> list) {
        this.context = context;
        this.list = list;
    }

    List<AcceptedFoodNgoModel>list;
    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.all_accepted_recyler,parent,false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewholder holder, int position) {
        AcceptedFoodNgoModel model=list.get(position);
        holder.vendorname.setText(model.getVendorName());
        holder.contact.setText(model.getPhone());
        holder.quantity.setText(model.getQuantity());
        holder.postedat.setText(model.getCreatedAt());
        holder.address.setText(model.getPickupAddress());
        holder.foodname.setText(model.getFoodName());

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
        TextView vendorname,quantity,foodname,contact,address,postedat;

        public viewholder(@NonNull View itemView) {
            super(itemView);
            vendorname=itemView.findViewById(R.id.vendorname1);
            quantity=itemView.findViewById(R.id.quantity4);
            foodname=itemView.findViewById(R.id.foodname1);
            contact=itemView.findViewById(R.id.contact1);
            address=itemView.findViewById(R.id.pickupaddress1);
            postedat=itemView.findViewById(R.id.timestamp1);

        }
    }
}
