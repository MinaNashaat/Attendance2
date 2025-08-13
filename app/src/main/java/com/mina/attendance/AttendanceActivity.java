package com.mina.attendance;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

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
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Database.schema.Ma5domTime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class AttendanceActivity extends BaseActivity {

    TextInputEditText date_input_Attendance;
    TextInputLayout calendarAttendance;
    TextView NumberOfAttendances;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);
        AdView adView = findViewById(R.id.adViewAttendance);
        MobileAds.initialize(this, initializationStatus -> {});

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
        int stage = getIntent().getIntExtra("stage" , 0);
        date_input_Attendance = findViewById(R.id.date_input_Attendance);
        calendarAttendance = findViewById(R.id.calendarAttendance);
        NumberOfAttendances = findViewById(R.id.NumberOfAttendances);
        RecyclerView recyclerAttendance = findViewById(R.id.recyclerAttendance);


        calendarAttendance.setEndIconOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        date_input_Attendance.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                Log.d("asd" , "afterTextChanged");
                if(!date_input_Attendance.getText().toString().equals("")){
                    List<? extends Ma5domTime> Ma5domenList;
//                    = Ma5domFactory.search(date_input_Attendance.getText().toString() , stage , AttendanceActivity.this);

                    if(stage == Constants.NURSERY_CODE)
                        Ma5domenList = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5domTime_nurseryDao().getAllAtendances();
                    else if(stage == Constants.PRIMARY_CODE)
                        Ma5domenList = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5domTime_primaryDao().getAllAtendances();
                    else if(stage == Constants.PREPARATORY_CODE)
                        Ma5domenList = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5domTime_preparatoryDao().getAllAtendances();
                    else if(stage == Constants.SECONDARY_CODE)
                        Ma5domenList = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5domTime_secondaryDao().getAllAtendances();
                    else if(stage == Constants.UNIVERSITYANDALUMNI_CODE)
                        Ma5domenList = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5domTime_universityِAndAlumniDao().getAllAtendances();
                    else
                        Ma5domenList = new ArrayList<>();
                    Log.d("asd" , Ma5domenList.size()+" afterTextChanged");
                    List<Integer> attendancesIDS = new ArrayList<>();
                    for (int i=0 ; i< Ma5domenList.size() ; i++){
                        Log.d("asd",convertDate(String.valueOf(Ma5domenList.get(i).date)));
                        Log.d("asd",date_input_Attendance.getText().toString());

                        if(convertDate(String.valueOf(Ma5domenList.get(i).date)).equals(date_input_Attendance.getText().toString())){
                            attendancesIDS.add(Ma5domenList.get(i).id_ma5dom);
                            Log.d("asd" , "in if afterTextChanged");
                        }
                    }

                    List<Ma5dom> mm = new ArrayList<>();
                    for(int i=0 ; i<attendancesIDS.size() ; i++){
                        mm.add(Ma5domFactory.getMa5domByID(stage,attendancesIDS.get(i),AttendanceActivity.this).get(0));


                    }

                    SheetAdapter adapter = new SheetAdapter(AttendanceActivity.this, mm , stage,()->{
                        checkAndShowAd();
                    });
                    recyclerAttendance.setLayoutManager(new LinearLayoutManager(AttendanceActivity.this));
                    recyclerAttendance.setAdapter(adapter);
                    int totalNumber=0;
                    if(stage==Constants.NURSERY_CODE)
                        totalNumber = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5dom_nurseryDao().getMa5domenCount();
                    else if(stage==Constants.PRIMARY_CODE)
                        totalNumber = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5dom_primaryDao().getMa5domenCount();
                    else if(stage==Constants.PREPARATORY_CODE)
                        totalNumber = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5dom_preparatoryDao().getMa5domenCount();
                    else if(stage==Constants.SECONDARY_CODE)
                        totalNumber = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5dom_secondaryDao().getMa5domenCount();
                    else if(stage==Constants.UNIVERSITYANDALUMNI_CODE)
                        totalNumber = DatabaseBuilder.getDatabase(AttendanceActivity.this).ma5dom_universityِAndAlumniDao().getMa5domenCount();

                    NumberOfAttendances.setText("عدد الحضور "+mm.size()+" من أصل "+totalNumber);
                }
                checkAndShowAd();
            }
        });


    }
    private void showDatePicker() {
        // Get the current date
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Show DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                AttendanceActivity.this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    // Format day and month to always be two digits
                    String formattedDay = String.format("%02d", selectedDay);
                    String formattedMonth = String.format("%02d", selectedMonth + 1);
                    String selectedDate = formattedDay + "/" + formattedMonth + "/" + selectedYear;
                    date_input_Attendance.setText(selectedDate);
                },
                year, month, day);
        datePickerDialog.show();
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
}