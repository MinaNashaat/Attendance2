package com.mina.attendance;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.mina.attendance.Database.nursery.Ma5domTime_nursery;
import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Database.schema.Ma5domTime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Dictionary;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegularMa5domenActivity extends BaseActivity {
    int stage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_regular_ma5domen);
        AdView adView = findViewById(R.id.adViewRegularMa5domen);
        MobileAds.initialize(this, initializationStatus -> {});

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
        stage = getIntent().getIntExtra("stage",0);

        showCustomDialog();
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCustomDialog();
            }
        });
    }
    String convertDate(String datee){
        SimpleDateFormat inputFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");
        try {
            Date date = inputFormat.parse(datee);
            String formattedDate = outputFormat.format(date);
            return formattedDate;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return "" ;
    }
    private void showCustomDialog() {
        // Inflate the custom dialog layout
        LayoutInflater inflater = LayoutInflater.from(this);
        View view = inflater.inflate(R.layout.dialog_layout, null);

        // Create AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        // Find Views
        Spinner spinner = view.findViewById(R.id.spinner_options);
        TextInputEditText edit_text_quantity = view.findViewById(R.id.edit_text_quantity);
        Button btnSubmit = view.findViewById(R.id.btn_submit);

        // Set up Spinner
        String[] options = {"السبت", "الأحد"  , "الأثنين" , "الثلاثاء" , "الأربعاء" , "الخميس" , "الجمعة"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, options);
        spinner.setAdapter(adapter);

        // Handle Button Click
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edit_text_quantity.getText().toString().equals("")) {
                    Toast.makeText(RegularMa5domenActivity.this, "من فضلك أختار عدد مرات الحضور", Toast.LENGTH_SHORT).show();
                }
                else {
                    List<Integer> list;
                    if(stage == Constants.NURSERY_CODE){
                        list = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5dom_nurseryDao().GetAllIDs();
                    }
                    else if(stage == Constants.PRIMARY_CODE){
                        list = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5dom_primaryDao().GetAllIDs();
                    }
                    else if(stage == Constants.PREPARATORY_CODE){
                        list = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5dom_preparatoryDao().GetAllIDs();
                    }
                    else if(stage == Constants.SECONDARY_CODE){
                        list = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5dom_secondaryDao().GetAllIDs();
                    }
                    else if(stage == Constants.UNIVERSITYANDALUMNI_CODE){
                        list = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5dom_universityِAndAlumniDao().GetAllIDs();
                    }
                    else{
                        list = new ArrayList<>();
                    }
                    Map <Integer , List<String>> attendances = new HashMap<>();


                    for(int i=0 ; i<list.size() ; i++){
                        List<? extends Ma5domTime> m = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5domTime_nurseryDao().getAllAtendanceByID(list.get(i));

                        if(stage == Constants.NURSERY_CODE){
                            m = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5domTime_nurseryDao().getAllAtendanceByID(list.get(i));
                        }
                        else if(stage == Constants.PRIMARY_CODE){
                            m = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5domTime_primaryDao().getAllAtendanceByID(list.get(i));
                        }
                        else if(stage == Constants.PREPARATORY_CODE){
                            m = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5domTime_preparatoryDao().getAllAtendanceByID(list.get(i));
                        }
                        else if(stage == Constants.SECONDARY_CODE){
                            m = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5domTime_secondaryDao().getAllAtendanceByID(list.get(i));
                        }
                        else if(stage == Constants.UNIVERSITYANDALUMNI_CODE){
                            m = DatabaseBuilder.getDatabase(RegularMa5domenActivity.this).ma5domTime_universityِAndAlumniDao().getAllAtendanceByID(list.get(i));
                        }
                        List<String> temp = new ArrayList<>();
                        for(int j=0 ; j< m.size() ; j++){
                            temp.add(convertDate(m.get(j).date+""));
                        }
                        attendances.put( list.get(i) ,new ArrayList<>(temp));
                        m.clear();
                        temp.clear();
                    }

                    LocalDate today = LocalDate.now();
                    LocalDate previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.SATURDAY));
                    if(spinner.getSelectedItem().toString().equals("السبت")){
                        previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.SATURDAY));
                    }
                    else if(spinner.getSelectedItem().toString().equals("الأحد")){
                        previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.SUNDAY));
                    }
                    else if(spinner.getSelectedItem().toString().equals("الأثنين")){
                        previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.MONDAY));
                    }
                    else if(spinner.getSelectedItem().toString().equals("الثلاثاء")){
                        previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.TUESDAY));
                    }
                    else if(spinner.getSelectedItem().toString().equals("الأربعاء")){
                        previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.WEDNESDAY));
                    }
                    else if(spinner.getSelectedItem().toString().equals("الخميس")){
                        previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.THURSDAY));
                    }
                    else if(spinner.getSelectedItem().toString().equals("الجمعة")){
                        previousDay = today.with(java.time.temporal.TemporalAdjusters.previous(DayOfWeek.FRIDAY));
                    }


                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    String formattedDate ;
                    int count =0 ;
                    List<Integer> winners = new ArrayList<>();

                    for (int i=0 ; i<list.size();i++){
                        for(int j=0 ; j < Integer.parseInt(edit_text_quantity.getText().toString()) ; j++){
                            if(j!=0){
                                previousDay = previousDay.minusDays(7);
                            }
                            formattedDate = previousDay.format(formatter);
                            if(attendances.get(list.get(i)).contains(formattedDate)){
                                count++;
                            }
                        }
                        if(count == Integer.parseInt(edit_text_quantity.getText().toString())){
                            winners.add(list.get(i));
                        }
                        count = 0;
                    }

                    List<Ma5dom> winnersList = new ArrayList<>();
                    for(int i=0 ; i< winners.size() ; i++){
                        winnersList.add(Ma5domFactory.getMa5domByID(stage , winners.get(i) , RegularMa5domenActivity.this).get(0));
                    }

                    RecyclerView RecyclerRegular = findViewById(R.id.RecyclerRegular);
                    SheetAdapter adapter = new SheetAdapter(RegularMa5domenActivity.this, winnersList , stage,()->{
                       checkAndShowAd();
                    });
                    RecyclerRegular.setLayoutManager(new LinearLayoutManager(RegularMa5domenActivity.this));
                    RecyclerRegular.setAdapter(adapter);
                    dialog.dismiss();
                    checkAndShowAd();
                }
            }
        });
        // Show Dialog
        dialog.show();
    }
}