package com.mina.attendance.ConfessionFatherProxy;

import android.content.Context;

import com.mina.attendance.Database.schema.ConfessionFather;

import java.util.List;

public abstract class ConfessionFatherProxyParent {
    abstract boolean AddConfessionFather(String name , int code , Context context);

    abstract boolean DeleteConfessionFather(int id , int code , Context context);

    public abstract List<? extends ConfessionFather> getConfessionFathers(int code , Context context);

    public abstract String getConfessionFatherByID(int ID , int code , Context context);

}
