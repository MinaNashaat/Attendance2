package com.mina.attendance;

import androidx.room.TypeConverter;

import java.util.Date;

public class Converters {
    // Convert Long (timestamp) to Date
    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    // Convert Date to Long (timestamp)
    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }
}

