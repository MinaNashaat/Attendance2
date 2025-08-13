package com.mina.attendance.Database.secondary;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;

import com.mina.attendance.Database.schema.Ma5domPhone;

@Entity(
        tableName = "ma5dom_phone_secondary",
        primaryKeys = {"id_ma5dom", "phone"},
        foreignKeys = @ForeignKey(
                entity = Ma5dom_secondary.class,
                parentColumns = "id_ma5dom",
                childColumns = "id_ma5dom",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5domPhone_secondary extends Ma5domPhone {
}

