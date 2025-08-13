package com.mina.attendance.Database.preparatory;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.mina.attendance.Database.nursery.Ma5domTime_nursery;

import java.util.List;

@Dao
public interface Ma5domTime_preparatoryDao {
    @Insert
    void insertMa5domTime(Ma5domTime_preparatory ma5domTime_preparatory);

    @Query("SELECT * FROM ma5dom_time_preparatory WHERE id_ma5dom=:id")
    List<Ma5domTime_preparatory> getAllAtendanceByID(int id);

    @Query("SELECT * FROM ma5dom_time_preparatory ")
    List<Ma5domTime_nursery> getAllAtendances();
}

