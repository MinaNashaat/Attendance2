package com.mina.attendance.Ma5domProxy;

import android.content.Context;
import android.util.Log;

import androidx.appcompat.app.AlertDialog;

import com.mina.attendance.Constants;
import com.mina.attendance.Database.schema.Ma5dom;

public class Ma5domProxy extends Ma5domProxyParent {

    Ma5domProxyConcrete Ma5domProxyConcrete = new Ma5domProxyConcrete();
    @Override
    public boolean AddMa5dom(String name, String age, String email, String address, String birthDate, String confessionFather, String extraData, int stage, byte[] image , boolean containImage, Context context,String phone1,
                             String phone2) {
        if(name.equals("")||
           age.equals(Constants.CHOOSESTAGE)||
           address.equals("")||
           birthDate.equals("")||
           confessionFather.equals(Constants.CONFESSIONFATHER)||
           confessionFather.equals(Constants.ADDCONFESSIONFATHER)||
                phone1.equals("")){
               showAlertDialog(context,Constants.COMPLETEALL);
               return false;
        }
        return Ma5domProxyConcrete.AddMa5dom(name , age , email , address, birthDate ,confessionFather , extraData , stage , image , containImage , context , phone1, phone2);
    }

    @Override
    public boolean UpdateMa5dom(int id, String name, String age, String email, String address, String birthDate, String confessionFather, String extraData, int stage, byte[] image, boolean containImage, Context context,String phone1,
                                String phone2) {
        if(name.equals("")||
                age.equals(Constants.CHOOSESTAGE)||
                address.equals("")||
                birthDate.equals("")||
                confessionFather.equals(Constants.CONFESSIONFATHER)){
            showAlertDialog(context,Constants.COMPLETEALL);
            return false;
        }
        return Ma5domProxyConcrete.UpdateMa5dom(id,name , age , email , address, birthDate ,confessionFather , extraData , stage , image , containImage , context , phone1, phone2);

    }

    @Override
    public void DeleteMa5dom(int id, int stage, Context context) {
        Ma5domProxyConcrete.DeleteMa5dom(id,stage,context);
    }

    @Override
    public Ma5dom GetMa5domByID(int id, int code, Context context) {
        return Ma5domProxyConcrete.GetMa5domByID(id,code,context);
    }

    @Override
    public void TarheelDof3a(int code, Context context) {


        Ma5domProxyConcrete.TarheelDof3a(code , context);
    }


    private void showAlertDialog(Context context, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> {
                    dialog.dismiss(); // Close the dialog
                });
        AlertDialog alert = builder.create();
        alert.show();
    }
}
