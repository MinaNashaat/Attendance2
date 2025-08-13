package com.mina.attendance.ConfessionFatherProxy;

import android.content.Context;

import com.mina.attendance.Constants;
import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.preparatory.ConfessionFather_preparatory;
import com.mina.attendance.Database.primary.ConfessionFather_primary;
import com.mina.attendance.Database.schema.ConfessionFather;
import com.mina.attendance.Database.secondary.ConfessionFather_secondary;
import com.mina.attendance.Database.universityِAndAlumni.ConfessionFather_universityِAndAlumni;
import com.mina.attendance.DatabaseBuilder;

import java.util.Collections;
import java.util.List;

public class ConfessionFatherProxyConcrete extends ConfessionFatherProxyParent{
    @Override
    boolean AddConfessionFather(String name, int code, Context context) {

        if (code == Constants.NURSERY_CODE){
            ConfessionFather_nursery confessionFather = new ConfessionFather_nursery();
            confessionFather.name = name;
            DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().insertConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.PRIMARY_CODE){
            ConfessionFather_primary confessionFather = new ConfessionFather_primary();
            confessionFather.name = name;
            DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().insertConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.PREPARATORY_CODE){
            ConfessionFather_preparatory confessionFather = new ConfessionFather_preparatory();
            confessionFather.name = name;
            DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().insertConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.SECONDARY_CODE){
            ConfessionFather_secondary confessionFather = new ConfessionFather_secondary();
            confessionFather.name = name;
            DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().insertConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.UNIVERSITYANDALUMNI_CODE){
            ConfessionFather_universityِAndAlumni confessionFather = new ConfessionFather_universityِAndAlumni();
            confessionFather.name = name;
            DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().insertConfessionFather(confessionFather);
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    boolean DeleteConfessionFather(int id, int code, Context context) {
        if (code == Constants.NURSERY_CODE){
            ConfessionFather_nursery confessionFather = new ConfessionFather_nursery();
            confessionFather.id_confession_father = id;
            DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().deleteConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.PRIMARY_CODE){
            ConfessionFather_primary confessionFather = new ConfessionFather_primary();
            confessionFather.id_confession_father = id;
            DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().deleteConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.PREPARATORY_CODE){
            ConfessionFather_preparatory confessionFather = new ConfessionFather_preparatory();
            confessionFather.id_confession_father = id;
            DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().deleteConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.SECONDARY_CODE){
            ConfessionFather_secondary confessionFather = new ConfessionFather_secondary();
            confessionFather.id_confession_father = id;
            DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().deleteConfessionFather(confessionFather);
            return true;
        }
        else if (code == Constants.UNIVERSITYANDALUMNI_CODE){
            ConfessionFather_universityِAndAlumni confessionFather = new ConfessionFather_universityِAndAlumni();
            confessionFather.id_confession_father = id;
            DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().deleteConfessionFather(confessionFather);
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    public List<? extends ConfessionFather> getConfessionFathers(int code , Context context) {
        List<? extends ConfessionFather> confessionFathers = null;
        if(code == Constants.NURSERY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().getAll();
        else if(code == Constants.PRIMARY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().getAll();
        else if(code == Constants.PREPARATORY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().getAll();
        else if(code == Constants.SECONDARY_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().getAll();
        else if(code == Constants.UNIVERSITYANDALUMNI_CODE)
            confessionFathers = DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().getAll();
        return confessionFathers;
    }

    @Override
    public String getConfessionFatherByID(int ID, int code, Context context) {
        String name ="";
        if(code == Constants.NURSERY_CODE)
            name = DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().getConfessionFatherById(ID).name;
        else if(code == Constants.PRIMARY_CODE)
            name = DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().getConfessionFatherById(ID).name;
        else if(code == Constants.PREPARATORY_CODE)
            name = DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().getConfessionFatherById(ID).name;
        else if(code == Constants.SECONDARY_CODE)
            name = DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().getConfessionFatherById(ID).name;
        else if(code == Constants.UNIVERSITYANDALUMNI_CODE)
            name = DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().getConfessionFatherById(ID).name;
        return name;
    }


}
