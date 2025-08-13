package com.mina.attendance.Database.nursery;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ConfessionFather_nurseryDao {
    @Insert
    void insertConfessionFather(ConfessionFather_nursery confessionFather_nursery);

    @Update
    void updateConfessionFather(ConfessionFather_nursery confessionFather_nursery);

    @Delete
    void deleteConfessionFather(ConfessionFather_nursery confessionFather_nursery);

    @Query("SELECT * FROM confession_father_nursery WHERE id_confession_father = :id")
    ConfessionFather_nursery getConfessionFatherById(int id);

    @Query("SELECT id_confession_father FROM confession_father_nursery WHERE name =:name")
    int getIDConfessionFatherByName(String name);

    @Query("SELECT * FROM confession_father_nursery")
    List<ConfessionFather_nursery> getAll();
}

