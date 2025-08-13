package com.mina.attendance.Database.universityِAndAlumni;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import com.mina.attendance.Database.schema.Ma5dom;

@Entity(
        tableName = "ma5dom_universityِAndAlumni",
        foreignKeys = @ForeignKey(
                entity = ConfessionFather_universityِAndAlumni.class,
                parentColumns = "id_confession_father",
                childColumns = "id_confession_father",
                onDelete = ForeignKey.CASCADE
        )
)
public class Ma5dom_universityِAndAlumni extends Ma5dom {

}

