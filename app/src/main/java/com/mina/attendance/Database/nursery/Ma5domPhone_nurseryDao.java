package com.mina.attendance.Database.nursery;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.Ma5domPhone_nursery;

@Dao
public interface Ma5domPhone_nurseryDao {
    @Insert
    void insertMa5domPhone(Ma5domPhone_nursery ma5domPhone_nursery);

    @Update
    void updateMa5domPhone(Ma5domPhone_nursery ma5domPhone_nursery);

    @Delete
    void deleteMa5domPhone(Ma5domPhone_nursery ma5domPhone_nursery);
}

