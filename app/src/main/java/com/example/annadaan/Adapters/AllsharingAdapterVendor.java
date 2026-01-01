package com.example.annadaan.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.annadaan.ApiResponse.vendorfoodpush;
import com.example.annadaan.R;

import java.util.List;

public class AllsharingAdapterVendor extends RecyclerView.Adapter<AllsharingAdapterVendor.viewholder> {
    public AllsharingAdapterVendor(Context context, List<vendorfoodpush> list) {
        this.context = context;
        this.list = list;
    }

    Context context;
List<vendorfoodpush>list;

    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.vendor_all_sharing_recyler,parent,false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewholder holder, int position) {
        vendorfoodpush vendorfoodpush = list.get(position);
        holder.name.setText(vendorfoodpush.getFood_name() != null ? vendorfoodpush.getFood_name() : "N/A");
        holder.expirydate.setText(vendorfoodpush.getExpiry_datetime() != null ? vendorfoodpush.getExpiry_datetime() : "N/A");
        holder.foodid.setText(String.valueOf(vendorfoodpush.getFood_id()));
        holder.phone.setText(vendorfoodpush.getPhone_number() != null ? vendorfoodpush.getPhone_number() : "N/A");
        holder.address.setText(vendorfoodpush.getPickup_address() != null ? vendorfoodpush.getPickup_address() : "N/A");
        holder.quantity.setText(vendorfoodpush.getQuantity() != null ? vendorfoodpush.getQuantity() : "N/A");
    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
TextView name,quantity,phone,address,expirydate,foodid;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            name=itemView.findViewById(R.id.name1);
            quantity=itemView.findViewById(R.id.quantity1);
            address=itemView.findViewById(R.id.address1);
            phone=itemView.findViewById(R.id.phone1);
            expirydate=itemView.findViewById(R.id.expirytime1);
            foodid=itemView.findViewById(R.id.foodid1);

        }
    }
}
