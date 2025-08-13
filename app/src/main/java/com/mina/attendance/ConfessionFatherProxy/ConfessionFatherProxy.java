package com.mina.attendance.ConfessionFatherProxy;

import android.content.Context;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.mina.attendance.Constants;
import com.mina.attendance.Database.schema.ConfessionFather;
import com.mina.attendance.DatabaseBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ConfessionFatherProxy extends ConfessionFatherProxyParent {

    ConfessionFatherProxyConcrete confessionFatherProxyConcrete = new ConfessionFatherProxyConcrete();
    @Override
    public boolean AddConfessionFather(String name, int code, Context context) {
        if(name.equals("")){
            showAlertDialog(context,Constants.COMPLETEALL);
            return false;
        }
        List<? extends ConfessionFather> confessionFathers;
        if(code == Constants.NURSERY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().getAll();
        else if(code == Constants.PRIMARY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().getAll();
        else if(code == Constants.PREPARATORY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().getAll();
        else if(code == Constants.SECONDARY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().getAll();
        else if (code == Constants.UNIVERSITYANDALUMNI_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().getAll();
        else
            confessionFathers = new ArrayList<>();
        for (int i=0 ; i<confessionFathers.size() ; i++){
            if(confessionFathers.get(i).name.equals(name)){
                Toast.makeText(context , Constants.REGISTERFAILCONFESSIONFATHER , Toast.LENGTH_SHORT).show();
                return false;
            }
        }
        return confessionFatherProxyConcrete.AddConfessionFather(name , code , context);

    }

    @Override
    public boolean DeleteConfessionFather(int id, int code, Context context) {
        return confessionFatherProxyConcrete.DeleteConfessionFather(id , code , context);
    }

    @Override
    public List<? extends ConfessionFather> getConfessionFathers(int code , Context context) {
        return confessionFatherProxyConcrete.getConfessionFathers(code , context);
    }

    @Override
    public String getConfessionFatherByID(int ID, int code, Context context) {
        return confessionFatherProxyConcrete.getConfessionFatherByID(ID , code , context);
    }


    private void showAlertDialog(Context context, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> {
                    dialog.dismiss(); // Close the dialog
                });
        AlertDialog alert = builder.create();
        alert.show();
    }
}
