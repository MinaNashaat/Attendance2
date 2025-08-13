package com.mina.attendance;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Ma5domTimeProxy.Ma5domTimeProxy;
import com.mina.attendance.Ma5domTimeProxy.Ma5domTimeProxyConcrete;

import java.util.List;

public class SearchAdapter extends RecyclerView.Adapter<SearchAdapter.MyViewHolder>{
    private  Context context;
    private  List<? extends Ma5dom> Ma5domen;
    private Ma5domTimeProxy ma5domTimeProxy;
    private int Stage;
    public SearchAdapter(Context context, List<? extends Ma5dom> Ma5domen , int Stage) {
        this.context = context;
        this.Ma5domen = Ma5domen;
        this.Stage =Stage;
        ma5domTimeProxy = new Ma5domTimeProxy();
    }

    @NonNull
    @Override
    public SearchAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.ma5dom_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SearchAdapter.MyViewHolder holder, int position) {
            holder.Ma5domImage.setImageBitmap(BitmapFactory.decodeByteArray(Ma5domen.get(position).photo, 0, Ma5domen.get(position).photo.length));
        holder.Ma5domBarcode.setImageBitmap(generateBarcode(String.valueOf(Ma5domen.get(position).id_ma5dom) , 100 , 40));
        holder.Ma5domIDTV.setText(String.valueOf(Ma5domen.get(position).id_ma5dom));
        holder.Ma5domNameTV.setText(Ma5domen.get(position).name);
        holder.AttendBTN.setOnClickListener(v -> {
            ma5domTimeProxy.AddAttendance(Ma5domen.get(position).id_ma5dom , Stage , context);
        });
    }

    @Override
    public int getItemCount() {
        return Ma5domen.size();
    }
    static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView Ma5domImage, Ma5domBarcode;
        TextView Ma5domNameTV ,Ma5domIDTV;
        Button AttendBTN;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            Ma5domImage = itemView.findViewById(R.id.Ma5domImage);
            Ma5domBarcode = itemView.findViewById(R.id.Ma5domBarcode);
            Ma5domNameTV = itemView.findViewById(R.id.Ma5domNameTV);
            Ma5domIDTV = itemView.findViewById(R.id.Ma5domIDTV);
            AttendBTN = itemView.findViewById(R.id.AttendBTN);
        }
    }
    public static Bitmap generateBarcode(String input, int width, int height) {
        try {
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            BitMatrix bitMatrix = barcodeEncoder.encode(input, BarcodeFormat.CODE_128, width, height);
            return barcodeEncoder.createBitmap(bitMatrix);
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }
}
