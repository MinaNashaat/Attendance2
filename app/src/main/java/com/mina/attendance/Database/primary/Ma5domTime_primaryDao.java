package com.mina.attendance.Database.primary;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.mina.attendance.Database.nursery.Ma5domTime_nursery;

import java.util.List;

@Dao
public interface Ma5domTime_primaryDao {
    @Insert
    void insertMa5domTime(Ma5domTime_primary ma5domTime_primary);

    @Query("SELECT * FROM ma5dom_time_primary WHERE id_ma5dom=:id")
    List<Ma5domTime_primary> getAllAtendanceByID(int id);

    @Query("SELECT * FROM ma5dom_time_primary ")
    List<Ma5domTime_nursery> getAllAtendances();
}

