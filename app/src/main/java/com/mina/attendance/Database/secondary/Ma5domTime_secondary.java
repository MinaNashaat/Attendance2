package com.mina.attendance.Database.secondary;

import androidx.room.Entity;
import androidx.room.ForeignKey;

import com.mina.attendance.Database.schema.Ma5domTime;

@Entity(
        tableName = "ma5dom_time_secondary",
        primaryKeys = {"id_ma5dom", "date"},
        foreignKeys = @ForeignKey(
                entity = Ma5dom_secondary.class,
                parentColumns = "id_ma5dom",
                childColumns = "id_ma5dom",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5domTime_secondary extends Ma5domTime {
}

