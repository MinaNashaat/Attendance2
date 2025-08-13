package com.mina.attendance.Database.universityِAndAlumni;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.Ma5domPhone_nursery;

@Dao
public interface Ma5domPhone_universityِAndAlumniDao {
    @Insert
    void insertMa5domPhone(Ma5domPhone_universityِAndAlumni ma5domPhone_universityِAndAlumni);

    @Update
    void updateMa5domPhone(Ma5domPhone_universityِAndAlumni ma5domPhone_universityِAndAlumni);

    @Delete
    void deleteMa5domPhone(Ma5domPhone_universityِAndAlumni ma5domPhone_universityِAndAlumni);
}

