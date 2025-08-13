package com.mina.attendance.Database.preparatory;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.Ma5domPhone_nursery;

@Dao
public interface Ma5domPhone_preparatoryDao {
    @Insert
    void insertMa5domPhone(Ma5domPhone_preparatory ma5domPhone_preparatory);

    @Update
    void updateMa5domPhone(Ma5domPhone_preparatory ma5domPhone_preparatory);

    @Delete
    void deleteMa5domPhone(Ma5domPhone_preparatory ma5domPhone_preparatory);
}

