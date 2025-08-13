package com.mina.attendance.Database.schema;

import androidx.room.PrimaryKey;

public abstract class Ma5dom {
    @PrimaryKey(autoGenerate = true)
    public int id_ma5dom; // Auto-generated primary key

    public String name;
    public String age;
    public String email;
    public String address;
    public String birth_date;
    public int id_confession_father;
    public String extra_data;
    public String phone1;
    public String phone2;
    public byte[] photo;

    public Ma5dom() {
        photo = new byte[0];
        extra_data = "";
        email = "";
        phone2 = "";
    }

    public int getId_ma5dom() {
        return id_ma5dom;
    }

    public void setId_ma5dom(int id_ma5dom) {
        this.id_ma5dom = id_ma5dom;
    }
}
