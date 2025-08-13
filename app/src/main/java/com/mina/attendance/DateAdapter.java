package com.mina.attendance;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mina.attendance.Database.schema.Ma5dom;

import java.util.List;

public class DateAdapter extends RecyclerView.Adapter<DateAdapter.MyViewHolder>{
    private Context context;
    private List<String> dates;


    public DateAdapter(Context context, List<String> dates) {
        this.context = context;
        this.dates = dates;
    }

    @NonNull
    @Override
    public DateAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DateAdapter.MyViewHolder holder, int position) {
        holder.textView.setText(dates.get(position));
    }

    @Override
    public int getItemCount() {
        return dates.size();
    }
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
        }
    }
}
