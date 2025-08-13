package com.mina.attendance;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.primary.ConfessionFather_primary;
import com.mina.attendance.Database.primary.Ma5dom_primary;
import com.mina.attendance.Database.universityِAndAlumni.Ma5dom_universityِAndAlumni;

import org.apache.poi.ss.formula.functions.Days;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAmount;
import java.util.Date;

public class MainActivity extends BaseActivity {
    Button NurseryBTN;
    Button PrimaryBTN;
    Button PreparatoryBTN;
    Button SecondaryBTN;
    Button UniversityAndAlumniBTN;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        init();
        NurseryBTN.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this , HomeActivity.class);
            intent.putExtra("stage" , Constants.NURSERY_CODE);
            startActivity(intent);
            checkAndShowAd();
        });
        PrimaryBTN.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this , HomeActivity.class);
            intent.putExtra("stage" , Constants.PRIMARY_CODE);
            startActivity(intent);
            checkAndShowAd();
        });
        PreparatoryBTN.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this , HomeActivity.class);
            intent.putExtra("stage" , Constants.PREPARATORY_CODE);
            startActivity(intent);
            checkAndShowAd();
        });
        SecondaryBTN.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this , HomeActivity.class);
            intent.putExtra("stage" , Constants.SECONDARY_CODE);
            startActivity(intent);
            checkAndShowAd();
        });
        UniversityAndAlumniBTN.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this , HomeActivity.class);
            intent.putExtra("stage" , Constants.UNIVERSITYANDALUMNI_CODE);
            startActivity(intent);
            checkAndShowAd();
        });
    }


    void init(){
        NurseryBTN = findViewById(R.id.NurseryBTN);
        PrimaryBTN = findViewById(R.id.PrimaryBTN);
        PreparatoryBTN = findViewById(R.id.PreparatoryBTN);
        SecondaryBTN = findViewById(R.id.SecondaryBTN);
        UniversityAndAlumniBTN = findViewById(R.id.UniversityAndAlumniBTN);
    }
    protected void exit(){
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
        alertDialog.setTitle("خروج")
                .setMessage("هل تريد الخروج من التطبيق ؟")
                .setCancelable(true)
                .setPositiveButton("نعم", (dialogInterface, i) -> finishAffinity())
                .setNegativeButton("لا", (dialogInterface, i) -> dialogInterface.dismiss())
                .create()
                .show();
    }

    @Override
    public void onBackPressed() {
        exit();
    }
}