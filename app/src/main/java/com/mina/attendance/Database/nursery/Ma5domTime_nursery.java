package com.mina.attendance.Database.nursery;

import androidx.room.Entity;
import androidx.room.ForeignKey;

import com.mina.attendance.Database.schema.Ma5domTime;

@Entity(
        tableName = "ma5dom_time_nursery",
        primaryKeys = {"id_ma5dom", "date"},
        foreignKeys = @ForeignKey(
                entity = Ma5dom_nursery.class,
                parentColumns = "id_ma5dom",
                childColumns = "id_ma5dom",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5domTime_nursery extends Ma5domTime {
}

