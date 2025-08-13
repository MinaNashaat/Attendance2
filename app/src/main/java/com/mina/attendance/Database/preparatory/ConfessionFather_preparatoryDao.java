package com.mina.attendance.Database.preparatory;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.primary.ConfessionFather_primary;

import java.util.List;

@Dao
public interface ConfessionFather_preparatoryDao {
    @Insert
    void insertConfessionFather(ConfessionFather_preparatory confessionFather_preparatory);

    @Update
    void updateConfessionFather(ConfessionFather_preparatory confessionFather_preparatory);

    @Delete
    void deleteConfessionFather(ConfessionFather_preparatory confessionFather_preparatory);

    @Query("SELECT * FROM confession_father_preparatory WHERE id_confession_father = :id")
    ConfessionFather_preparatory getConfessionFatherById(int id);

    @Query("SELECT * FROM confession_father_preparatory")
    List<ConfessionFather_preparatory> getAll();

    @Query("SELECT id_confession_father FROM confession_father_preparatory WHERE name =:name")
    int getIDConfessionFatherByName(String name);
}

