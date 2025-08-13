package com.mina.attendance.Database.nursery;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.schema.Ma5dom;

@Entity(
        tableName = "ma5dom_nursery",
        foreignKeys = @ForeignKey(
                entity = ConfessionFather_nursery.class,
                parentColumns = "id_confession_father",
                childColumns = "id_confession_father",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5dom_nursery extends Ma5dom {
    // No additional properties required
}
