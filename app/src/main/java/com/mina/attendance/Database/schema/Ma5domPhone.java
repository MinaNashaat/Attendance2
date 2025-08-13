package com.mina.attendance.Database.schema;

import androidx.annotation.NonNull;

public abstract class Ma5domPhone {
    @NonNull
    public int id_ma5dom;
    @NonNull
    public String phone;





    public int getId_ma5dom() {
        return id_ma5dom;
    }

    public void setId_ma5dom(int id_ma5dom) {
        this.id_ma5dom = id_ma5dom;
    }

    @NonNull
    public String getPhone() {
        return phone;
    }

    public void setPhone(@NonNull String phone) {
        this.phone = phone;
    }
}
