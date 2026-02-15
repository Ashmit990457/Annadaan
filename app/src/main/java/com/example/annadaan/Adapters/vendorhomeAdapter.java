package com.example.annadaan.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.L;
import com.example.annadaan.ApiResponse.AcceptedFoodModel;
import com.example.annadaan.R;

import java.util.List;

public class vendorhomeAdapter extends RecyclerView.Adapter<vendorhomeAdapter.viewholder>{
    public vendorhomeAdapter(List<AcceptedFoodModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    List<AcceptedFoodModel>list;

Context context;
    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(context).inflate(R.layout.home_recyler_frament,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewholder holder, int position) {
  AcceptedFoodModel model=list.get(position);
  holder.name.setText(model.getVendorName());
  holder.foodname.setText(model.getFoodName());
  holder.quantity.setText(model.getQuantity());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
TextView name,quantity,foodname;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            name=itemView.findViewById(R.id.name2);
            quantity=itemView.findViewById(R.id.quantity2);
            foodname=itemView.findViewById(R.id.food);

        }
    }
}
