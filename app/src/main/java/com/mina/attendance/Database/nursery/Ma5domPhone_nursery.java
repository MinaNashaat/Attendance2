package com.mina.attendance.Database.nursery;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;

import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.schema.Ma5domPhone;

@Entity(
        tableName = "ma5dom_phone_nursery",
        primaryKeys = {"id_ma5dom", "phone"},
        foreignKeys = @ForeignKey(
                entity = Ma5dom_nursery.class,
                parentColumns = "id_ma5dom",
                childColumns = "id_ma5dom",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5domPhone_nursery extends Ma5domPhone {
}

