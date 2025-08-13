package com.mina.attendance.Database.universityِAndAlumni;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.primary.ConfessionFather_primary;

import java.util.List;

@Dao
public interface ConfessionFather_universityِAndAlumniDao {
    @Insert
    void insertConfessionFather(ConfessionFather_universityِAndAlumni confessionFather_universityِAndAlumni);

    @Update
    void updateConfessionFather(ConfessionFather_universityِAndAlumni confessionFather_universityِAndAlumni);

    @Delete
    void deleteConfessionFather(ConfessionFather_universityِAndAlumni confessionFather_universityِAndAlumni);

    @Query("SELECT * FROM confession_father_universityِAndAlumni WHERE id_confession_father = :id")
    ConfessionFather_universityِAndAlumni getConfessionFatherById(int id);

    @Query("SELECT * FROM confession_father_universityِAndAlumni")
    List<ConfessionFather_universityِAndAlumni> getAll();

    @Query("SELECT id_confession_father FROM confession_father_universityِAndAlumni WHERE name =:name")
    int getIDConfessionFatherByName(String name);
}

