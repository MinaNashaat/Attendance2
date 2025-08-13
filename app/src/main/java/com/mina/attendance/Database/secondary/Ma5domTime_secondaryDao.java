package com.mina.attendance.Database.secondary;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.mina.attendance.Database.nursery.Ma5domTime_nursery;

import java.util.List;

@Dao
public interface Ma5domTime_secondaryDao {
    @Insert
    void insertMa5domTime(Ma5domTime_secondary ma5domTime_secondary);

    @Query("SELECT * FROM ma5dom_time_secondary WHERE id_ma5dom=:id")
    List<Ma5domTime_secondary> getAllAtendanceByID(int id);

    @Query("SELECT * FROM ma5dom_time_secondary ")
    List<Ma5domTime_nursery> getAllAtendances();
}

