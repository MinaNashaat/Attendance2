package com.mina.attendance.Database.primary;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.Ma5domPhone_nursery;

@Dao
public interface Ma5domPhone_primaryDao {
    @Insert
    void insertMa5domPhone(Ma5domPhone_primary ma5domPhone_primary);

    @Update
    void updateMa5domPhone(Ma5domPhone_primary ma5domPhone_primary);

    @Delete
    void deleteMa5domPhone(Ma5domPhone_primary ma5domPhone_primary);
}

