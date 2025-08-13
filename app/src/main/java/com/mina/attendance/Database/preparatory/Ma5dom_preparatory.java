package com.mina.attendance.Database.preparatory;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import com.mina.attendance.Database.schema.Ma5dom;

@Entity(
        tableName = "ma5dom_preparatory",
        foreignKeys = @ForeignKey(
                entity = ConfessionFather_preparatory.class,
                parentColumns = "id_confession_father",
                childColumns = "id_confession_father",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5dom_preparatory extends Ma5dom {

}

