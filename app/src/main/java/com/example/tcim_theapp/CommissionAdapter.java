package com.example.tcim_theapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CommissionAdapter extends RecyclerView.Adapter<CommissionAdapter.ViewHolder> {
    private Context context;
    private List<CommissionModel> commissionList;

    public CommissionAdapter(Context context, List<CommissionModel> list) {
        this.context = context;
        this.commissionList = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView commissionImage;
        TextView commissionTitle;
        Button commissionButton;

        public ViewHolder(View itemView) {
            super(itemView);
            commissionImage = itemView.findViewById(R.id.commissionImage);
            commissionTitle = itemView.findViewById(R.id.commissionTitle);
            commissionButton = itemView.findViewById(R.id.commissionButton);
        }
    }

    @Override
    public CommissionAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_commission, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CommissionAdapter.ViewHolder holder, int position) {
        CommissionModel item = commissionList.get(position);
        holder.commissionImage.setImageResource(item.getImageResId());
        holder.commissionTitle.setText(item.getTitle());

        holder.commissionButton.setOnClickListener(v -> {
            Intent intent = new Intent(context, item.getActivityClass());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return commissionList.size();
    }
}
