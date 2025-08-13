package com.mina.attendance;

import android.os.Bundle;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Database.schema.Ma5domTime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AttendanceHistoryActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance_history);
        RecyclerView AttendanceHistoryRecycler = findViewById(R.id.AttendanceHistoryRecycler);

        int stage = getIntent().getIntExtra("stage" , 0);
        int id = getIntent().getIntExtra("id" , 0);
        List< ? extends Ma5domTime> attendances;
        if(stage == Constants.NURSERY_CODE)
            attendances = DatabaseBuilder.getDatabase(AttendanceHistoryActivity.this).ma5domTime_nurseryDao().getAllAtendanceByID(id);
        else if(stage == Constants.PRIMARY_CODE)
            attendances = DatabaseBuilder.getDatabase(AttendanceHistoryActivity.this).ma5domTime_primaryDao().getAllAtendanceByID(id);
        else if(stage == Constants.PREPARATORY_CODE)
            attendances = DatabaseBuilder.getDatabase(AttendanceHistoryActivity.this).ma5domTime_preparatoryDao().getAllAtendanceByID(id);
        else if(stage == Constants.SECONDARY_CODE)
            attendances = DatabaseBuilder.getDatabase(AttendanceHistoryActivity.this).ma5domTime_secondaryDao().getAllAtendanceByID(id);
        else if(stage == Constants.UNIVERSITYANDALUMNI_CODE)
            attendances = DatabaseBuilder.getDatabase(AttendanceHistoryActivity.this).ma5domTime_universityِAndAlumniDao().getAllAtendanceByID(id);
        else
            attendances = new ArrayList<>();
        List<String> attendances_string = new ArrayList<>();
        for(int i=0 ; i<attendances.size() ; i++){
            attendances_string.add(convertDate(attendances.get(i).date+""));
        }
        DateAdapter adapter = new DateAdapter(AttendanceHistoryActivity.this , attendances_string);
        AttendanceHistoryRecycler.setLayoutManager(new LinearLayoutManager(AttendanceHistoryActivity.this));
        AttendanceHistoryRecycler.setAdapter(adapter);

    }
    String convertDate(String datee){
        SimpleDateFormat inputFormat = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy");
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy - HH:mm");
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