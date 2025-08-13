package com.mina.attendance.Ma5domTimeProxy;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.mina.attendance.Constants;
import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Database.schema.Ma5domTime;
import com.mina.attendance.DatabaseBuilder;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Ma5domTimeProxy extends Ma5domTimeProxyParent {
    Ma5domTimeProxyConcrete ma5domTimeProxyConcrete = new Ma5domTimeProxyConcrete();
    @Override
    public void AddAttendance(int ID, int Stage, Context context) {
        List<? extends Ma5domTime> Attendances = new ArrayList<>();
        if (Stage == Constants.NURSERY_CODE){
            Attendances = DatabaseBuilder.getDatabase(context).ma5domTime_nurseryDao().getAllAtendanceByID(ID);
        }
        else if (Stage == Constants.PREPARATORY_CODE){
            Attendances = DatabaseBuilder.getDatabase(context).ma5domTime_preparatoryDao().getAllAtendanceByID(ID);
        }
        else if (Stage == Constants.PRIMARY_CODE){
            Attendances = DatabaseBuilder.getDatabase(context).ma5domTime_primaryDao().getAllAtendanceByID(ID);
        }
        else if (Stage == Constants.SECONDARY_CODE){
            Attendances = DatabaseBuilder.getDatabase(context).ma5domTime_secondaryDao().getAllAtendanceByID(ID);
        }
        else if (Stage == Constants.UNIVERSITYANDALUMNI_CODE){
            Attendances = DatabaseBuilder.getDatabase(context).ma5domTime_universityِAndAlumniDao().getAllAtendanceByID(ID);
        }

        SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date date = new Date();
        for(int i=0 ; i<Attendances.size();i++){
            if(outputFormat.format(Attendances.get(i).date).equals(outputFormat.format(date))){
                Toast.makeText(context ,Constants.ATTENDFAIL , Toast.LENGTH_SHORT).show();
                return;
            }
        }
        ma5domTimeProxyConcrete.AddAttendance(ID,Stage,context);

    }
}
