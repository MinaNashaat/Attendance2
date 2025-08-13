package com.mina.attendance.Database.schema;

import androidx.room.PrimaryKey;

public abstract class ConfessionFather {
    @PrimaryKey(autoGenerate = true)
    public int id_confession_father;

    public String name;



    public int getId_confession_father() {
        return id_confession_father;
    }

    public void setId_confession_father(int id_confession_father) {
        this.id_confession_father = id_confession_father;
    }
}
