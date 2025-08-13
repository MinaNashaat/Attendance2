package com.mina.attendance.Database.universityِAndAlumni;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.mina.attendance.Database.nursery.Ma5domTime_nursery;

import java.util.List;

@Dao
public interface Ma5domTime_universityِAndAlumniDao {
    @Insert
    void insertMa5domTime(Ma5domTime_universityِAndAlumni ma5domTime_universityِAndAlumni);

    @Query("SELECT * FROM ma5dom_time_universityِAndAlumni WHERE id_ma5dom=:id")
    List<Ma5domTime_universityِAndAlumni> getAllAtendanceByID(int id);

    @Query("SELECT * FROM ma5dom_time_universityِAndAlumni ")
    List<Ma5domTime_nursery> getAllAtendances();
}

