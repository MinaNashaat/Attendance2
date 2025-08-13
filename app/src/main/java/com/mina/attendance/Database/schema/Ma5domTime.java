package com.mina.attendance.Database.schema;

import androidx.annotation.NonNull;
import androidx.room.TypeConverters;

import com.mina.attendance.Converters;

import java.util.Date;

public abstract class Ma5domTime {
    public int id_ma5dom;
    @NonNull
    @TypeConverters(Converters.class)
    public Date date; // Mark as non-nullable


    public int getId_ma5dom() {
        return id_ma5dom;
    }

    public void setId_ma5dom(int id_ma5dom) {
        this.id_ma5dom = id_ma5dom;
    }

//    public long getTime() {
//        return time;
//    }
//
//    public void setTime(long time) {
//        this.time = time;
//    }
}
