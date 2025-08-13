package com.mina.attendance;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Ma5domTimeProxy.Ma5domTimeProxy;

import java.util.ArrayList;
import java.util.List;

public class AttendanceRegistrationActivity extends BaseActivity {

    TextInputLayout  ScanBarcodeIV;
    TextInputEditText NameOrBarcode;
    RecyclerView recyclerSearch;
    int stage;
    ActivityResultLauncher<Intent> barcodeLauncher;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance_registration);

        init();
        AdView adView = findViewById(R.id.adViewAttendanceRegisteration);
        MobileAds.initialize(this, initializationStatus -> {});

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
        NameOrBarcode.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(!NameOrBarcode.getText().toString().equals("")){
                    List<? extends Ma5dom> Ma5domenList = Ma5domFactory.search(NameOrBarcode.getText().toString() , stage , AttendanceRegistrationActivity.this);
                    SearchAdapter adapter = new SearchAdapter(AttendanceRegistrationActivity.this, Ma5domenList , stage);
                    recyclerSearch.setLayoutManager(new LinearLayoutManager(AttendanceRegistrationActivity.this));
                    recyclerSearch.setAdapter(adapter);
                }

            }

            @Override
            public void afterTextChanged(Editable s) {
                if(NameOrBarcode.getText().toString().equals("")){
                    List<? extends Ma5dom> Ma5domenList = new ArrayList<>();
                    SearchAdapter adapter = new SearchAdapter(AttendanceRegistrationActivity.this, Ma5domenList , stage);
                    recyclerSearch.setLayoutManager(new LinearLayoutManager(AttendanceRegistrationActivity.this));
                    recyclerSearch.setAdapter(adapter);
                }
            }
        });
        ScanBarcodeIV.setStartIconOnClickListener(v -> {
            Intent intent = new Intent(AttendanceRegistrationActivity.this, CaptureActivity.class);
            barcodeLauncher.launch(intent);
        });

    }

    void init(){
        ScanBarcodeIV = findViewById(R.id.ScanBarcodeIV);
        NameOrBarcode = findViewById(R.id.NameOrBarcode);
        recyclerSearch = findViewById(R.id.recyclerSearch);
        stage = getIntent().getIntExtra("stage" , 0);
        barcodeLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        String scannedBarcode = result.getData().getStringExtra("SCAN_RESULT");
                        Ma5domTimeProxy ma5domTimeProxy = new Ma5domTimeProxy();
                        ma5domTimeProxy.AddAttendance(Integer.parseInt(scannedBarcode) ,stage , AttendanceRegistrationActivity.this);
                    }
                });

    }
}