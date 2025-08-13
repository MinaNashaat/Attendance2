package com.mina.attendance.Database.primary;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;

import com.mina.attendance.Database.schema.Ma5domPhone;

@Entity(
        tableName = "ma5dom_phone_primary",
        primaryKeys = {"id_ma5dom", "phone"},
        foreignKeys = @ForeignKey(
                entity = Ma5dom_primary.class,
                parentColumns = "id_ma5dom",
                childColumns = "id_ma5dom",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5domPhone_primary extends Ma5domPhone {
}

