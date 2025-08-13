package com.mina.attendance.Database.primary;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.ConfessionFather_nursery;

import java.util.List;

@Dao
public interface ConfessionFather_primaryDao {
    @Insert
    void insertConfessionFather(ConfessionFather_primary confessionFather_primary);

    @Update
    void updateConfessionFather(ConfessionFather_primary confessionFather_primary);

    @Delete
    void deleteConfessionFather(ConfessionFather_primary confessionFather_primary);

    @Query("SELECT * FROM confession_father_primary WHERE id_confession_father = :id")
    ConfessionFather_primary getConfessionFatherById(int id);

    @Query("SELECT * FROM confession_father_primary")
    List<ConfessionFather_primary> getAll();

    @Query("SELECT id_confession_father FROM confession_father_primary WHERE name =:name")
    int getIDConfessionFatherByName(String name);
}

