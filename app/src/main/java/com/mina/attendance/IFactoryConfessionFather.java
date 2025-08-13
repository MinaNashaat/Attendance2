package com.mina.attendance;

import android.content.Context;

import com.mina.attendance.Database.schema.ConfessionFather;

import java.util.List;

public interface IFactoryConfessionFather {
    List<ConfessionFather> createConfessionFathers(int code , Context context);
}
