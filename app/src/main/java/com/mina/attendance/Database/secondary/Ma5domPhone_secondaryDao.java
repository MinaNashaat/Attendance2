package com.mina.attendance.Database.secondary;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.Ma5domPhone_nursery;

@Dao
public interface Ma5domPhone_secondaryDao {
    @Insert
    void insertMa5domPhone(Ma5domPhone_secondary ma5domPhone_secondary);

    @Update
    void updateMa5domPhone(Ma5domPhone_secondary ma5domPhone_secondary);

    @Delete
    void deleteMa5domPhone(Ma5domPhone_secondary ma5domPhone_secondary);
}

