package com.mina.attendance.Database.secondary;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.primary.Ma5dom_primary;

import java.util.List;

@Dao
public interface Ma5dom_secondaryDao {
    @Insert
    long insertMa5dom(Ma5dom_secondary ma5dom_secondary);

    @Delete
    void deleteMa5dom(Ma5dom_secondary ma5domSecondary);

    @Update
    void updateMa5dom(Ma5dom_secondary ma5domSecondary);

    @Query("SELECT * FROM ma5dom_secondary WHERE id_ma5dom = :id")
    Ma5dom_secondary getMa5domById(int id);

    @Query("SELECT * FROM Ma5dom_secondary")
    List<Ma5dom_secondary> getAllMa5doms();

    @Query("select * from Ma5dom_secondary where name LIKE '%' || :name || '%'" )
    List<Ma5dom_secondary> search(String name);

    @Query("SELECT * FROM Ma5dom_secondary WHERE id_ma5dom = :id")
    List<Ma5dom_secondary> getMa5domListById(int id);

    @Query("SELECT id_ma5dom FROM Ma5dom_secondary")
    List<Integer> GetAllIDs();


    @Query("SELECT name FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domNameByID(int id);

    @Query("SELECT id_confession_father FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    int GetMa5domConfessionFatherIDByID(int id);

    @Query("SELECT email FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domEmailByID(int id);

    @Query("SELECT address FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domAddressByID(int id);

    @Query("SELECT age FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domAgeByID(int id);

    @Query("SELECT birth_date FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domBirthDateByID(int id);

    @Query("SELECT extra_data FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domExtraDataByID(int id);

    @Query("SELECT phone1 FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domPhone1ByID(int id);

    @Query("SELECT phone2 FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    String GetMa5domPhone2ByID(int id);

    @Query("SELECT photo FROM Ma5dom_secondary WHERE id_ma5dom=:id")
    byte[] GetMa5domPhotoByID(int id);

    @Query("SELECT COUNT(*) FROM Ma5dom_secondary")
    int getMa5domenCount();
}

