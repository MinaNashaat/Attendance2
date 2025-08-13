package com.mina.attendance.Database.nursery;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.mina.attendance.Database.nursery.Ma5domTime_nursery;
import com.mina.attendance.Database.schema.Ma5domTime;

import java.util.List;

@Dao
public interface Ma5domTime_nurseryDao {
    @Insert
    void insertMa5domTime(Ma5domTime_nursery ma5domTime_nursery);

    @Query("SELECT * FROM ma5dom_time_nursery WHERE id_ma5dom=:id")
    List<Ma5domTime_nursery> getAllAtendanceByID(int id);

    @Query("SELECT * FROM ma5dom_time_nursery ")
    List<Ma5domTime_nursery> getAllAtendances();


}

