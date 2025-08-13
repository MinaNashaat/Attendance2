package com.mina.attendance;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Ma5domTimeProxy.Ma5domTimeProxy;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

public class SheetAdapter extends RecyclerView.Adapter<SheetAdapter.MyViewHolder>{
    private Context context;
    private List<? extends Ma5dom> Ma5domen;
    private int Stage;
    private OnItemClickListener listener;
    public SheetAdapter(Context context, List<? extends Ma5dom> Ma5domen , int Stage, OnItemClickListener listener) {
        this.context = context;
        this.Ma5domen = Ma5domen;
        this.Stage =Stage;
        this.listener = listener;
    }

    public interface OnItemClickListener {
        void onItemClick(); // Function to be called
    }

    @NonNull
    @Override
    public SheetAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.ma5dom_item_sheet, parent, false);
        return new SheetAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SheetAdapter.MyViewHolder holder, int position) {
        try{
            holder.Ma5domImageSheet.setImageBitmap(BitmapFactory.decodeByteArray(Ma5domen.get(position).photo, 0, Ma5domen.get(position).photo.length));
        }catch (Exception e){
            holder.Ma5domImageSheet.setImageBitmap(BitmapFactory.decodeResource(context.getResources(), R.drawable.baseline_person_24));
        }
        holder.Ma5domSheetBarcode.setImageBitmap(generateBarcode(String.valueOf(Ma5domen.get(position).id_ma5dom) , 100 , 40));
        holder.Ma5domIDSheetTV.setText(String.valueOf(Ma5domen.get(position).id_ma5dom));
        holder.Ma5domNameSheetTV.setText(Ma5domen.get(position).name);

        holder.Ma5domImageSheet.setOnClickListener(v -> {Preview(position);listener.onItemClick();});
        holder.Ma5domSheetBarcode.setOnClickListener(v -> {Preview(position);listener.onItemClick();});
        holder.Ma5domIDSheetTV.setOnClickListener(v -> {Preview(position);listener.onItemClick();});
        holder.Ma5domNameSheetTV.setOnClickListener(v -> {Preview(position);listener.onItemClick();});



        holder.DownloadBarcodeIV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Inflate the layout you want to capture
                View layoutView = LayoutInflater.from(context).inflate(R.layout.activity_download_barcode, null);

                // Access views in the layout and modify content dynamically
                TextView Ma5domNameSheetTVDownload = layoutView.findViewById(R.id.Ma5domNameSheetTVDownload);
                TextView Ma5domPhoneSheetTVDownload = layoutView.findViewById(R.id.Ma5domPhoneSheetTVDownload);
                TextView Ma5domIDSheetTVDownload = layoutView.findViewById(R.id.Ma5domIDSheetTVDownload);
                ImageView Ma5domImageSheetDownload = layoutView.findViewById(R.id.Ma5domImageSheetDownload);
                ImageView Ma5domSheetBarcodeDownload = layoutView.findViewById(R.id.Ma5domSheetBarcodeDownload);

                Ma5domNameSheetTVDownload.setText(Ma5domen.get(position).name);
                Ma5domPhoneSheetTVDownload.setText(Ma5domen.get(position).phone1+"");
                Ma5domIDSheetTVDownload.setText(Ma5domen.get(position).id_ma5dom+"");
                Ma5domImageSheetDownload.setImageBitmap(BitmapFactory.decodeByteArray(Ma5domen.get(position).photo, 0, Ma5domen.get(position).photo.length));
                Ma5domSheetBarcodeDownload.setImageBitmap(generateBarcode(String.valueOf(Ma5domen.get(position).id_ma5dom) , 400 , 150));



                // Now capture and save the customized layout
                captureAndSaveImage(layoutView);
                listener.onItemClick();
            }
        });
    }

    @Override
    public int getItemCount() {
        return Ma5domen.size();
    }

    void Preview(int position){
        Intent intent = new Intent(context , Ma5domViewActivity.class);
        intent.putExtra("id" , Ma5domen.get(position).id_ma5dom);
        intent.putExtra("stage" , Stage);
        context.startActivity(intent);
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView Ma5domImageSheet, Ma5domSheetBarcode, DownloadBarcodeIV;
        TextView Ma5domNameSheetTV ,Ma5domIDSheetTV;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            Ma5domImageSheet = itemView.findViewById(R.id.Ma5domImageSheet);
            Ma5domSheetBarcode = itemView.findViewById(R.id.Ma5domSheetBarcode);
            Ma5domNameSheetTV = itemView.findViewById(R.id.Ma5domNameSheetTV);
            Ma5domIDSheetTV = itemView.findViewById(R.id.Ma5domIDSheetTV);
            DownloadBarcodeIV = itemView.findViewById(R.id.DownloadBarcodeIV);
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
    private void captureAndSaveImage(View view) {
        // Measure and layout the view (important for off-screen views)
        view.measure(View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());

        // Create bitmap
        Bitmap bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);

        // Save bitmap to gallery
        saveImageToGallery(bitmap);
    }

    private void saveImageToGallery(Bitmap bitmap) {
        String imageFileName = "IMG_" + System.currentTimeMillis() + ".jpg";
        File storageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "MyAppImages");

        if (!storageDir.exists()) {
            storageDir.mkdirs();
        }

        File imageFile = new File(storageDir, imageFileName);
        try {
            FileOutputStream fos = new FileOutputStream(imageFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
            fos.close();

            // Scan the file so it appears in the gallery
            MediaScannerConnection.scanFile(context, new String[]{imageFile.getAbsolutePath()}, null, (path, uri) -> {
                Toast.makeText(context, "Image saved to gallery!", Toast.LENGTH_SHORT).show();
            });
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
