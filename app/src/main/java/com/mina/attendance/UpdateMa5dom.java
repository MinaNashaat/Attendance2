package com.mina.attendance;

import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.preparatory.Ma5dom_preparatory;
import com.mina.attendance.Database.primary.Ma5dom_primary;
import com.mina.attendance.Database.secondary.Ma5dom_secondary;
import com.mina.attendance.Database.universityِAndAlumni.Ma5dom_universityِAndAlumni;

public abstract class UpdateMa5dom {

    abstract long  UpdateMa5domNursery(Ma5dom_nursery ma5domNursery);
    abstract long  UpdateMa5domPrimary(Ma5dom_primary ma5domPrimary);
    abstract long  UpdateMa5domPreparatory(Ma5dom_preparatory ma5domPreparatory);
    abstract long  UpdateMa5domSecondary(Ma5dom_secondary ma5domSecondary);
    abstract long  UpdateMa5domUniversityAndAlumni(Ma5dom_universityِAndAlumni ma5domUniversityِAndAlumni);

}
