package com.mina.attendance.Ma5domTimeProxy;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.mina.attendance.Constants;
import com.mina.attendance.Database.nursery.Ma5domTime_nursery;
import com.mina.attendance.Database.preparatory.Ma5domTime_preparatory;
import com.mina.attendance.Database.primary.Ma5domTime_primary;
import com.mina.attendance.Database.secondary.Ma5domTime_secondary;
import com.mina.attendance.Database.universityِAndAlumni.Ma5domTime_universityِAndAlumni;
import com.mina.attendance.DatabaseBuilder;

import java.util.Date;

public class Ma5domTimeProxyConcrete extends Ma5domTimeProxyParent {
    @Override
    public void AddAttendance(int ID, int Stage , Context context) {
        try{
            if (Stage == Constants.NURSERY_CODE){
                Ma5domTime_nursery ma5domTime_nursery = new Ma5domTime_nursery();
                ma5domTime_nursery.id_ma5dom = ID;
                ma5domTime_nursery.date = new Date();
                DatabaseBuilder.getDatabase(context).ma5domTime_nurseryDao().insertMa5domTime(ma5domTime_nursery);
                Toast.makeText(context , Constants.ATTENDSUCCESS , Toast.LENGTH_SHORT).show();
            }
            else if(Stage == Constants.PRIMARY_CODE){
                Ma5domTime_primary ma5domTime_primary = new Ma5domTime_primary();
                ma5domTime_primary.id_ma5dom = ID;
                ma5domTime_primary.date = new Date();
                DatabaseBuilder.getDatabase(context).ma5domTime_primaryDao().insertMa5domTime(ma5domTime_primary);
                Toast.makeText(context , Constants.ATTENDSUCCESS , Toast.LENGTH_SHORT).show();
            }
            else if(Stage == Constants.PREPARATORY_CODE){
                Ma5domTime_preparatory ma5domTime_preparatory = new Ma5domTime_preparatory();
                ma5domTime_preparatory.id_ma5dom = ID;
                ma5domTime_preparatory.date = new Date();
                DatabaseBuilder.getDatabase(context).ma5domTime_preparatoryDao().insertMa5domTime(ma5domTime_preparatory);
                Toast.makeText(context , Constants.ATTENDSUCCESS , Toast.LENGTH_SHORT).show();
            }
            else if(Stage == Constants.SECONDARY_CODE){
                Ma5domTime_secondary ma5domTime_secondary = new Ma5domTime_secondary();
                ma5domTime_secondary.id_ma5dom = ID;
                ma5domTime_secondary.date = new Date();
                DatabaseBuilder.getDatabase(context).ma5domTime_secondaryDao().insertMa5domTime(ma5domTime_secondary);
                Toast.makeText(context , Constants.ATTENDSUCCESS , Toast.LENGTH_SHORT).show();
            }
            else if(Stage == Constants.UNIVERSITYANDALUMNI_CODE){
                Ma5domTime_universityِAndAlumni ma5domTime_universityِAndAlumni = new Ma5domTime_universityِAndAlumni();
                ma5domTime_universityِAndAlumni.id_ma5dom = ID;
                ma5domTime_universityِAndAlumni.date = new Date();
                DatabaseBuilder.getDatabase(context).ma5domTime_universityِAndAlumniDao().insertMa5domTime(ma5domTime_universityِAndAlumni);
                Toast.makeText(context , Constants.ATTENDSUCCESS , Toast.LENGTH_SHORT).show();
            }
        }catch (Exception e){
            Toast.makeText(context ,Constants.WRONGBARCODE , Toast.LENGTH_SHORT).show();
        }

    }
}
