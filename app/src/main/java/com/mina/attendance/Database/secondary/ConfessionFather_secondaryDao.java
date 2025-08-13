package com.mina.attendance.Database.secondary;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.primary.ConfessionFather_primary;

import java.util.List;

@Dao
public interface ConfessionFather_secondaryDao {
    @Insert
    void insertConfessionFather(ConfessionFather_secondary confessionFather_secondary);

    @Update
    void updateConfessionFather(ConfessionFather_secondary confessionFather_secondary);

    @Delete
    void deleteConfessionFather(ConfessionFather_secondary confessionFather_secondary);

    @Query("SELECT * FROM confession_father_secondary WHERE id_confession_father = :id")
    ConfessionFather_secondary getConfessionFatherById(int id);

    @Query("SELECT * FROM confession_father_secondary")
    List<ConfessionFather_secondary> getAll();

    @Query("SELECT id_confession_father FROM confession_father_secondary WHERE name =:name")
    int getIDConfessionFatherByName(String name);
}

