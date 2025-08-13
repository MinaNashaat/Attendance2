package com.mina.attendance.Ma5domProxy;

import android.content.Context;

import com.mina.attendance.Database.schema.Ma5dom;

public abstract class Ma5domProxyParent {

    abstract boolean  AddMa5dom(String name ,
                             String age ,
                             String email ,
                             String address ,
                             String birthDate ,
                             String confessionFather ,
                             String extraData,
                             int stage,
                             byte[] image,
                             boolean containImage,
                             Context context,
                             String phone1,
                             String phone2);
    abstract boolean UpdateMa5dom(int id,
                               String name ,
                               String age ,
                               String email ,
                               String address ,
                               String birthDate ,
                               String confessionFather ,
                               String extraData,
                               int stage,
                               byte[] image,
                               boolean containImage,
                               Context context,
                               String phone1,
                               String phone2);

    abstract void DeleteMa5dom(int id , int stage , Context context);


    abstract Ma5dom GetMa5domByID(int id , int code , Context context);

    abstract void TarheelDof3a(int code , Context context);

}
