package com.mina.attendance;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.mina.attendance.Database.schema.Ma5dom;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BirthdaysActivity extends BaseActivity {

    int stage;
    RecyclerView BirthdaysRecycler;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_birthdays);

        init();
        AdView adView = findViewById(R.id.adViewBirthDay);
        MobileAds.initialize(this, initializationStatus -> {});

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
        Ma5domFactory ma5domFactory = new Ma5domFactory();
        List<? extends Ma5dom> ma5domen =  ma5domFactory.getMa5domen(stage , this);
        List<Ma5dom> ActualMa5domen =new ArrayList<>();
        Date date = new Date();
        for(int i= 0 ; i< ma5domen.size() ; i++){
            if(convertShortDate(ma5domen.get(i).birth_date).equals(convertLongDate(String.valueOf(date)))){
                ActualMa5domen.add(ma5domen.get(i));
            }
        }
        SheetAdapter adapter = new SheetAdapter(this, ActualMa5domen , stage,()->{
            checkAndShowAd();
        });
        BirthdaysRecycler.setLayoutManager(new LinearLayoutManager(this));
        BirthdaysRecycler.setAdapter(adapter);


    }
    void init(){
        stage = getIntent().getIntExtra("stage" , 0);
        BirthdaysRecycler = findViewById(R.id.BirthdaysRecycler);
    }
    String convertLongDate(String datee){
        SimpleDateFormat inputFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");
        SimpleDateFormat outputFormat = new SimpleDateFormat("MM");
        try {
            Date date = inputFormat.parse(datee);
            String formattedDate = outputFormat.format(date);
            return formattedDate;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return "" ;
    }
    String convertShortDate(String datee){
        SimpleDateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat outputFormat = new SimpleDateFormat("MM");
        try {
            Date date = inputFormat.parse(datee);
            String formattedDate = outputFormat.format(date);
            return formattedDate;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return "" ;
    }
}