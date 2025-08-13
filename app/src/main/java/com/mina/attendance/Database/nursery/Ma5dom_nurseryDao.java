package com.mina.attendance.Database.nursery;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.mina.attendance.Database.nursery.Ma5dom_nursery;

import java.util.List;

@Dao
public interface Ma5dom_nurseryDao {
    @Insert
    long insertMa5dom(Ma5dom_nursery ma5dom_nursery);

    @Delete
    void deleteMa5dom(Ma5dom_nursery ma5dom_nursery);

    @Update
    void updateMa5dom(Ma5dom_nursery ma5dom_nursery);

    @Query("SELECT * FROM ma5dom_nursery WHERE id_ma5dom = :id")
    Ma5dom_nursery getMa5domById(int id);

    @Query("SELECT * FROM Ma5dom_nursery")
    List<Ma5dom_nursery> getAllMa5doms();


    @Query("select * from Ma5dom_nursery where name LIKE '%' || :name || '%'" )
    List<Ma5dom_nursery> search(String name);

    @Query("SELECT * FROM ma5dom_nursery WHERE id_ma5dom = :id")
    List<Ma5dom_nursery> getMa5domListById(int id);

    @Query("SELECT id_ma5dom FROM ma5dom_nursery")
    List<Integer> GetAllIDs();


    @Query("SELECT name FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domNameByID(int id);

    @Query("SELECT id_confession_father FROM ma5dom_nursery WHERE id_ma5dom=:id")
    int GetMa5domConfessionFatherIDByID(int id);

    @Query("SELECT email FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domEmailByID(int id);

    @Query("SELECT address FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domAddressByID(int id);

    @Query("SELECT age FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domAgeByID(int id);

    @Query("SELECT birth_date FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domBirthDateByID(int id);

    @Query("SELECT extra_data FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domExtraDataByID(int id);

    @Query("SELECT phone1 FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domPhone1ByID(int id);

    @Query("SELECT phone2 FROM ma5dom_nursery WHERE id_ma5dom=:id")
    String GetMa5domPhone2ByID(int id);

    @Query("SELECT photo FROM ma5dom_nursery WHERE id_ma5dom=:id")
    byte[] GetMa5domPhotoByID(int id);

    @Query("SELECT COUNT(*) FROM ma5dom_nursery")
    int getMa5domenCount();
}

