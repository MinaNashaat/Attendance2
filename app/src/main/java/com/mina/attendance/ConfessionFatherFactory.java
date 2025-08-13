package com.mina.attendance;

import android.content.Context;

import com.mina.attendance.Database.schema.ConfessionFather;

import java.util.ArrayList;
import java.util.List;

public class ConfessionFatherFactory {


    public List<? extends ConfessionFather> getConfessionFather(int code , Context context) {
        if(code == Constants.NURSERY_CODE)
            return  DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().getAll();
        else if(code == Constants.PRIMARY_CODE)
            return  DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().getAll();
        else if(code == Constants.PREPARATORY_CODE)
            return  DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().getAll();
        else if(code == Constants.SECONDARY_CODE)
            return  DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().getAll();
        else if(code == Constants.UNIVERSITYANDALUMNI_CODE)
            return  DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().getAll();
        return new ArrayList<>();
    }
}
