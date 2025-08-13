package com.mina.attendance;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.nursery.ConfessionFather_nurseryDao;
import com.mina.attendance.Database.nursery.Ma5domPhone_nursery;
import com.mina.attendance.Database.nursery.Ma5domPhone_nurseryDao;
import com.mina.attendance.Database.nursery.Ma5domTime_nursery;
import com.mina.attendance.Database.nursery.Ma5domTime_nurseryDao;
import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.nursery.Ma5dom_nurseryDao;
import com.mina.attendance.Database.preparatory.ConfessionFather_preparatory;
import com.mina.attendance.Database.preparatory.ConfessionFather_preparatoryDao;
import com.mina.attendance.Database.preparatory.Ma5domPhone_preparatory;
import com.mina.attendance.Database.preparatory.Ma5domPhone_preparatoryDao;
import com.mina.attendance.Database.preparatory.Ma5domTime_preparatory;
import com.mina.attendance.Database.preparatory.Ma5domTime_preparatoryDao;
import com.mina.attendance.Database.preparatory.Ma5dom_preparatory;
import com.mina.attendance.Database.preparatory.Ma5dom_preparatoryDao;
import com.mina.attendance.Database.primary.ConfessionFather_primary;
import com.mina.attendance.Database.primary.ConfessionFather_primaryDao;
import com.mina.attendance.Database.primary.Ma5domPhone_primary;
import com.mina.attendance.Database.primary.Ma5domPhone_primaryDao;
import com.mina.attendance.Database.primary.Ma5domTime_primary;
import com.mina.attendance.Database.primary.Ma5domTime_primaryDao;
import com.mina.attendance.Database.primary.Ma5dom_primary;
import com.mina.attendance.Database.primary.Ma5dom_primaryDao;
import com.mina.attendance.Database.secondary.ConfessionFather_secondary;
import com.mina.attendance.Database.secondary.ConfessionFather_secondaryDao;
import com.mina.attendance.Database.secondary.Ma5domPhone_secondary;
import com.mina.attendance.Database.secondary.Ma5domPhone_secondaryDao;
import com.mina.attendance.Database.secondary.Ma5domTime_secondary;
import com.mina.attendance.Database.secondary.Ma5domTime_secondaryDao;
import com.mina.attendance.Database.secondary.Ma5dom_secondary;
import com.mina.attendance.Database.secondary.Ma5dom_secondaryDao;
import com.mina.attendance.Database.universityِAndAlumni.ConfessionFather_universityِAndAlumni;
import com.mina.attendance.Database.universityِAndAlumni.ConfessionFather_universityِAndAlumniDao;
import com.mina.attendance.Database.universityِAndAlumni.Ma5domPhone_universityِAndAlumni;
import com.mina.attendance.Database.universityِAndAlumni.Ma5domPhone_universityِAndAlumniDao;
import com.mina.attendance.Database.universityِAndAlumni.Ma5domTime_universityِAndAlumni;
import com.mina.attendance.Database.universityِAndAlumni.Ma5domTime_universityِAndAlumniDao;
import com.mina.attendance.Database.universityِAndAlumni.Ma5dom_universityِAndAlumni;
import com.mina.attendance.Database.universityِAndAlumni.Ma5dom_universityِAndAlumniDao;

@Database(entities = {ConfessionFather_nursery.class, Ma5dom_nursery.class, Ma5domPhone_nursery.class, Ma5domTime_nursery.class,
                      ConfessionFather_primary.class, Ma5dom_primary.class, Ma5domPhone_primary.class, Ma5domTime_primary.class,
                      ConfessionFather_preparatory.class, Ma5dom_preparatory.class, Ma5domPhone_preparatory.class, Ma5domTime_preparatory.class,
                      ConfessionFather_secondary.class, Ma5dom_secondary.class, Ma5domPhone_secondary.class, Ma5domTime_secondary.class,
                      ConfessionFather_universityِAndAlumni.class, Ma5dom_universityِAndAlumni.class, Ma5domPhone_universityِAndAlumni.class, Ma5domTime_universityِAndAlumni.class,}, version =1, exportSchema = false)
@TypeConverters({Converters.class})
public abstract class DatabaseBuilder extends RoomDatabase {
    public abstract ConfessionFather_nurseryDao confessionFather_nurseryDao();
    public abstract Ma5dom_nurseryDao ma5dom_nurseryDao();
    public abstract Ma5domPhone_nurseryDao ma5domPhone_nurseryDao();
    public abstract Ma5domTime_nurseryDao ma5domTime_nurseryDao();

    public abstract ConfessionFather_primaryDao confessionFather_primaryDao();
    public abstract Ma5dom_primaryDao ma5dom_primaryDao();
    public abstract Ma5domPhone_primaryDao ma5domPhone_primaryDao();
    public abstract Ma5domTime_primaryDao ma5domTime_primaryDao();

    public abstract ConfessionFather_preparatoryDao confessionFather_preparatoryDao();
    public abstract Ma5dom_preparatoryDao ma5dom_preparatoryDao();
    public abstract Ma5domPhone_preparatoryDao ma5domPhone_preparatoryDao();
    public abstract Ma5domTime_preparatoryDao ma5domTime_preparatoryDao();

    public abstract ConfessionFather_secondaryDao confessionFather_secondaryDao();
    public abstract Ma5dom_secondaryDao ma5dom_secondaryDao();
    public abstract Ma5domPhone_secondaryDao ma5domPhone_secondaryDao();
    public abstract Ma5domTime_secondaryDao ma5domTime_secondaryDao();

    public abstract ConfessionFather_universityِAndAlumniDao confessionFather_universityِAndAlumniDao();
    public abstract Ma5dom_universityِAndAlumniDao ma5dom_universityِAndAlumniDao();
    public abstract Ma5domPhone_universityِAndAlumniDao ma5domPhone_universityِAndAlumniDao();
    public abstract Ma5domTime_universityِAndAlumniDao ma5domTime_universityِAndAlumniDao();

    private static volatile DatabaseBuilder INSTANCE;
//    private static final int NUMBER_OF_THREADS = 4;
//    static final ExecutorService databaseWriteExecutor =
//            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static synchronized DatabaseBuilder getDatabase(final Context context) {

        if (INSTANCE == null) {

            INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            DatabaseBuilder.class, "Ma5domen")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return INSTANCE;
    }
}