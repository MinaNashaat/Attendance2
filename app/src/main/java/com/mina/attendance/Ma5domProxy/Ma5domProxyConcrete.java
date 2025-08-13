package com.mina.attendance.Ma5domProxy;

import static android.app.Activity.RESULT_OK;
import static androidx.activity.result.ActivityResultCallerKt.registerForActivityResult;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.OpenableColumns;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import com.mina.attendance.Constants;
import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.preparatory.Ma5dom_preparatory;
import com.mina.attendance.Database.primary.Ma5dom_primary;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Database.secondary.Ma5dom_secondary;
import com.mina.attendance.Database.universityِAndAlumni.Ma5dom_universityِAndAlumni;
import com.mina.attendance.DatabaseBuilder;
import com.mina.attendance.Ma5domFactory;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ma5domProxyConcrete extends Ma5domProxyParent {

    @Override
    boolean AddMa5dom(String name, String age, String email, String address, String birthDate, String confessionFather, String extraData, int stage,byte[] image ,  boolean containImage, Context context,String phone1, String phone2) {
        if(stage == Constants.NURSERY_CODE){
            Ma5dom_nursery ma5dom = new Ma5dom_nursery();
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().insertMa5dom(ma5dom);
            return true;
        }
        else if(stage == Constants.PRIMARY_CODE){
            Ma5dom_primary ma5dom = new Ma5dom_primary();
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
             DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().insertMa5dom(ma5dom);
            return true;
        }
        else if(stage == Constants.PREPARATORY_CODE){
            Ma5dom_preparatory ma5dom = new Ma5dom_preparatory();
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
             DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().insertMa5dom(ma5dom);
            return true;
        }
        else if(stage == Constants.SECONDARY_CODE){
            Ma5dom_secondary ma5dom = new Ma5dom_secondary();
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().insertMa5dom(ma5dom);
            return true;
        }
        else if(stage == Constants.UNIVERSITYANDALUMNI_CODE){
            Ma5dom_universityِAndAlumni ma5dom = new Ma5dom_universityِAndAlumni();
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().insertMa5dom(ma5dom);
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    boolean UpdateMa5dom(int id, String name, String age, String email, String address, String birthDate, String confessionFather, String extraData, int stage, byte[] image, boolean containImage, Context context , String phone1 , String phone2) {
        if(stage == Constants.NURSERY_CODE){
            Ma5dom_nursery ma5dom = new Ma5dom_nursery();
            ma5dom.id_ma5dom = id;
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().updateMa5dom(ma5dom);
            Toast.makeText(context , Constants.UPDATEDSUCCESSFULLY , Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(stage == Constants.PRIMARY_CODE){
            Ma5dom_primary ma5dom = new Ma5dom_primary();
            ma5dom.id_ma5dom = id;
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().updateMa5dom(ma5dom);
            Toast.makeText(context , Constants.UPDATEDSUCCESSFULLY , Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(stage == Constants.PREPARATORY_CODE){
            Ma5dom_preparatory ma5dom = new Ma5dom_preparatory();
            ma5dom.id_ma5dom = id;
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().updateMa5dom(ma5dom);
            Toast.makeText(context , Constants.UPDATEDSUCCESSFULLY , Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(stage == Constants.SECONDARY_CODE){
            Ma5dom_secondary ma5dom = new Ma5dom_secondary();
            ma5dom.id_ma5dom = id;
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().updateMa5dom(ma5dom);
            Toast.makeText(context , Constants.UPDATEDSUCCESSFULLY , Toast.LENGTH_SHORT).show();
            return true;
        }
        else if(stage == Constants.UNIVERSITYANDALUMNI_CODE){
            Ma5dom_universityِAndAlumni ma5dom = new Ma5dom_universityِAndAlumni();
            ma5dom.id_ma5dom = id;
            ma5dom.name = name;
            ma5dom.age = age;
            ma5dom.email = email;
            ma5dom.address = address;
            ma5dom.birth_date = birthDate;
            ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().getIDConfessionFatherByName(confessionFather);
            ma5dom.extra_data = extraData;
            if(containImage){
                ma5dom.photo = Arrays.copyOf(image , image.length);
            }
            ma5dom.phone1 = phone1;
            ma5dom.phone2 = phone2;
            DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().updateMa5dom(ma5dom);
            Toast.makeText(context , Constants.UPDATEDSUCCESSFULLY , Toast.LENGTH_SHORT).show();
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    void DeleteMa5dom(int id, int stage, Context context) {
        if(stage == Constants.NURSERY_CODE){
            Ma5dom_nursery ma5dom = new Ma5dom_nursery();
            ma5dom.id_ma5dom = id;
            DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().deleteMa5dom(ma5dom);
        }
        else if(stage == Constants.PRIMARY_CODE){
            Ma5dom_primary ma5dom = new Ma5dom_primary();
            ma5dom.id_ma5dom = id;
            DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().deleteMa5dom(ma5dom);
        }
        else if(stage == Constants.PREPARATORY_CODE){
            Ma5dom_preparatory ma5dom = new Ma5dom_preparatory();
            ma5dom.id_ma5dom = id;
            DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().deleteMa5dom(ma5dom);
        }
        else if(stage == Constants.SECONDARY_CODE){
            Ma5dom_secondary ma5dom = new Ma5dom_secondary();
            ma5dom.id_ma5dom = id;
            DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().deleteMa5dom(ma5dom);
        }
        else if(stage == Constants.UNIVERSITYANDALUMNI_CODE){
            Ma5dom_universityِAndAlumni ma5dom = new Ma5dom_universityِAndAlumni();
            ma5dom.id_ma5dom = id;
            DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().deleteMa5dom(ma5dom);
        }
    }

    @Override
    Ma5dom GetMa5domByID(int id, int code, Context context) {
        Ma5dom ma5dom = null;
        if(code == Constants.NURSERY_CODE){
            try{
                ma5dom = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().getMa5domById(id);
            }catch (Exception e){
                ma5dom = new Ma5dom_nursery();
                ma5dom.id_ma5dom =id;
                ma5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domAgeByID(id);
                ma5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domAddressByID(id);
                ma5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domBirthDateByID(id);
                ma5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domEmailByID(id).toString();
                ma5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domExtraDataByID(id);
                ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domConfessionFatherIDByID(id);
                ma5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domNameByID(id);
                ma5dom.photo = new byte[0];
                ma5dom.phone1 = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domPhone1ByID(id);
                ma5dom.phone2 = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domPhone2ByID(id);
            }

        }

        else if(code == Constants.PRIMARY_CODE){
            try{
                ma5dom = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().getMa5domById(id);
            }catch (Exception e){
                ma5dom = new Ma5dom_primary();
                ma5dom.id_ma5dom =id;
                ma5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domAgeByID(id);
                ma5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domAddressByID(id);
                ma5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domBirthDateByID(id);
                ma5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domEmailByID(id).toString();
                ma5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domExtraDataByID(id);
                ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domConfessionFatherIDByID(id);
                ma5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domNameByID(id);
                ma5dom.photo = new byte[0];
                ma5dom.phone1 = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domPhone1ByID(id);
                ma5dom.phone2 = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domPhone2ByID(id);
            }
        }
        else if (code == Constants.PREPARATORY_CODE){
            try{
                ma5dom = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().getMa5domById(id);
            }catch (Exception e){
                ma5dom = new Ma5dom_preparatory();
                ma5dom.id_ma5dom =id;
                ma5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domAgeByID(id);
                ma5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domAddressByID(id);
                ma5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domBirthDateByID(id);
                ma5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domEmailByID(id).toString();
                ma5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domExtraDataByID(id);
                ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domConfessionFatherIDByID(id);
                ma5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domNameByID(id);
                ma5dom.photo = new byte[0];
                ma5dom.phone1 = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domPhone1ByID(id);
                ma5dom.phone2 = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domPhone2ByID(id);
            }
        }
        else if (code == Constants.SECONDARY_CODE){
            try{
                ma5dom = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().getMa5domById(id);
            }catch (Exception e){
                ma5dom = new Ma5dom_secondary();
                ma5dom.id_ma5dom =id;
                ma5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domAgeByID(id);
                ma5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domAddressByID(id);
                ma5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domBirthDateByID(id);
                ma5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domEmailByID(id).toString();
                ma5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domExtraDataByID(id);
                ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domConfessionFatherIDByID(id);
                ma5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domNameByID(id);
                ma5dom.photo = new byte[0];
                ma5dom.phone1 = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domPhone1ByID(id);
                ma5dom.phone2 = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domPhone2ByID(id);
            }
        }
        else if(code == Constants.UNIVERSITYANDALUMNI_CODE){
            try{
                ma5dom = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().getMa5domById(id);
            }catch (Exception e){
                ma5dom = new Ma5dom_universityِAndAlumni();
                ma5dom.id_ma5dom =id;
                ma5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domAgeByID(id);
                ma5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domAddressByID(id);
                ma5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domBirthDateByID(id);
                ma5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domEmailByID(id).toString();
                ma5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domExtraDataByID(id);
                ma5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domConfessionFatherIDByID(id);
                ma5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domNameByID(id);
                ma5dom.photo = new byte[0];
                ma5dom.phone1 = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domPhone1ByID(id);
                ma5dom.phone2 = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domPhone2ByID(id);
            }
        }
        return ma5dom;
    }

    @Override
    void TarheelDof3a(int code, Context context) {
        String fileName;
        // Create an Excel workbook
        XSSFWorkbook workbook = new XSSFWorkbook();
        // Create a sheet
        Sheet sheet = workbook.createSheet("Sheet1");
        // Create rows and cells
        Row row = sheet.createRow(0);  // Create the first row (index 0)
        Cell cell1 = row.createCell(0);  // Create the first cell (column 0)
        cell1.setCellValue("الأسم");
        Cell cell2 = row.createCell(1);  // Create the second cell (column 1)
        cell2.setCellValue("الأيميل");
        Cell cell3 = row.createCell(2);  // Create the second cell (column 1)
        cell3.setCellValue("العنوان");
        Cell cell4 = row.createCell(3);  // Create the second cell (column 1)
        cell4.setCellValue("تاريخ الميلاد");
        Cell cell5 = row.createCell(4);  // Create the second cell (column 1)
        cell5.setCellValue("أب الأعتراف");
        Cell cell6 = row.createCell(5);  // Create the second cell (column 1)
        cell6.setCellValue("رقم التليفون 1");
        Cell cell7 = row.createCell(6);  // Create the second cell (column 1)
        cell7.setCellValue("رقم التليفون 2");
        Cell cell8 = row.createCell(7);  // Create the second cell (column 1)
        cell8.setCellValue("ملاحظات");

        if(code == Constants.NURSERY_CODE){
            fileName = "ترحيل حضانة.xlsx";
            List<? extends Ma5dom> ma5domen = Ma5domFactory.getMa5domen(code , context);
            Row rowInsert;
            int counter = 1;
            for(int i=0 ; i<ma5domen.size() ; i++){
                if(ma5domen.get(i).age.equals("2")){
                    rowInsert = sheet.createRow(counter++);
                    rowInsert.createCell(0).setCellValue(ma5domen.get(i).name);
                    rowInsert.createCell(1).setCellValue(ma5domen.get(i).email);
                    rowInsert.createCell(2).setCellValue(ma5domen.get(i).address);
                    rowInsert.createCell(3).setCellValue(ma5domen.get(i).birth_date);
                    rowInsert.createCell(4).setCellValue(DatabaseBuilder.getDatabase(context).confessionFather_nurseryDao().getConfessionFatherById(ma5domen.get(i).id_confession_father).name);
                    rowInsert.createCell(5).setCellValue(ma5domen.get(i).phone1);
                    rowInsert.createCell(6).setCellValue(ma5domen.get(i).phone2);
                    rowInsert.createCell(7).setCellValue(ma5domen.get(i).extra_data);
                }
            }

            // Save to Documents directory
            File directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            File file = new File(directory, fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {

                workbook.write(fos);

                workbook.close();
                Ma5dom_nursery ma5domNursery = new Ma5dom_nursery();
                for(int i =0 ; i< ma5domen.size() ; i++){
                    if(ma5domen.get(i).age.equals("1")) {
                        ma5domNursery.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domNursery.name = ma5domen.get(i).name;
                        ma5domNursery.age = "2";
                        ma5domNursery.email = ma5domen.get(i).email;
                        ma5domNursery.address = ma5domen.get(i).address;
                        ma5domNursery.birth_date = ma5domen.get(i).birth_date;
                        ma5domNursery.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domNursery.extra_data = ma5domen.get(i).extra_data;
                        ma5domNursery.phone1 = ma5domen.get(i).phone1;
                        ma5domNursery.phone2 = ma5domen.get(i).phone2;
                        ma5domNursery.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().updateMa5dom(ma5domNursery);
                    }
                    else if(ma5domen.get(i).age.equals("2")) {
                        ma5domNursery.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().deleteMa5dom(ma5domNursery);
                    }
                }
                Toast.makeText(context, "Excel file saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(context, "Error saving file", Toast.LENGTH_SHORT).show();
            }
        }
        else if (code == Constants.PRIMARY_CODE){
            fileName = "ترحيل إبتدائي.xlsx";
            List<? extends Ma5dom> ma5domen = Ma5domFactory.getMa5domen(code , context);
            Row rowInsert;
            int counter = 1;
            for(int i=0 ; i<ma5domen.size() ; i++){
                if(ma5domen.get(i).age.equals("6")){
                    rowInsert = sheet.createRow(counter++);
                    rowInsert.createCell(0).setCellValue(ma5domen.get(i).name);
                    rowInsert.createCell(1).setCellValue(ma5domen.get(i).email);
                    rowInsert.createCell(2).setCellValue(ma5domen.get(i).address);
                    rowInsert.createCell(3).setCellValue(ma5domen.get(i).birth_date);
                    rowInsert.createCell(4).setCellValue(DatabaseBuilder.getDatabase(context).confessionFather_primaryDao().getConfessionFatherById(ma5domen.get(i).id_confession_father).name);
                    rowInsert.createCell(5).setCellValue(ma5domen.get(i).phone1);
                    rowInsert.createCell(6).setCellValue(ma5domen.get(i).phone2);
                    rowInsert.createCell(7).setCellValue(ma5domen.get(i).extra_data);
                }
            }
            // Save to Documents directory
            File directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            File file = new File(directory, fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
                workbook.close();

                Ma5dom_primary ma5domPrimary = new Ma5dom_primary();
                for(int i =0 ; i< ma5domen.size() ; i++){
                    if(ma5domen.get(i).age.equals("1")) {
                        ma5domPrimary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domPrimary.name = ma5domen.get(i).name;
                        ma5domPrimary.age = "2";
                        ma5domPrimary.email = ma5domen.get(i).email;
                        ma5domPrimary.address = ma5domen.get(i).address;
                        ma5domPrimary.birth_date = ma5domen.get(i).birth_date;
                        ma5domPrimary.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domPrimary.extra_data = ma5domen.get(i).extra_data;
                        ma5domPrimary.phone1 = ma5domen.get(i).phone1;
                        ma5domPrimary.phone2 = ma5domen.get(i).phone2;
                        ma5domPrimary.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().updateMa5dom(ma5domPrimary);
                    }
                    else if(ma5domen.get(i).age.equals("2")) {
                        ma5domPrimary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domPrimary.name = ma5domen.get(i).name;
                        ma5domPrimary.age = "3";
                        ma5domPrimary.email = ma5domen.get(i).email;
                        ma5domPrimary.address = ma5domen.get(i).address;
                        ma5domPrimary.birth_date = ma5domen.get(i).birth_date;
                        ma5domPrimary.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domPrimary.extra_data = ma5domen.get(i).extra_data;
                        ma5domPrimary.phone1 = ma5domen.get(i).phone1;
                        ma5domPrimary.phone2 = ma5domen.get(i).phone2;
                        ma5domPrimary.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().updateMa5dom(ma5domPrimary);
                    }
                    else if(ma5domen.get(i).age.equals("3")) {
                        ma5domPrimary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domPrimary.name = ma5domen.get(i).name;
                        ma5domPrimary.age = "4";
                        ma5domPrimary.email = ma5domen.get(i).email;
                        ma5domPrimary.address = ma5domen.get(i).address;
                        ma5domPrimary.birth_date = ma5domen.get(i).birth_date;
                        ma5domPrimary.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domPrimary.extra_data = ma5domen.get(i).extra_data;
                        ma5domPrimary.phone1 = ma5domen.get(i).phone1;
                        ma5domPrimary.phone2 = ma5domen.get(i).phone2;
                        ma5domPrimary.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().updateMa5dom(ma5domPrimary);
                    }
                    else if(ma5domen.get(i).age.equals("4")) {
                        ma5domPrimary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domPrimary.name = ma5domen.get(i).name;
                        ma5domPrimary.age = "5";
                        ma5domPrimary.email = ma5domen.get(i).email;
                        ma5domPrimary.address = ma5domen.get(i).address;
                        ma5domPrimary.birth_date = ma5domen.get(i).birth_date;
                        ma5domPrimary.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domPrimary.extra_data = ma5domen.get(i).extra_data;
                        ma5domPrimary.phone1 = ma5domen.get(i).phone1;
                        ma5domPrimary.phone2 = ma5domen.get(i).phone2;
                        ma5domPrimary.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().updateMa5dom(ma5domPrimary);
                    }
                    else if(ma5domen.get(i).age.equals("5")) {
                        ma5domPrimary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domPrimary.name = ma5domen.get(i).name;
                        ma5domPrimary.age = "6";
                        ma5domPrimary.email = ma5domen.get(i).email;
                        ma5domPrimary.address = ma5domen.get(i).address;
                        ma5domPrimary.birth_date = ma5domen.get(i).birth_date;
                        ma5domPrimary.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domPrimary.extra_data = ma5domen.get(i).extra_data;
                        ma5domPrimary.phone1 = ma5domen.get(i).phone1;
                        ma5domPrimary.phone2 = ma5domen.get(i).phone2;
                        ma5domPrimary.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().updateMa5dom(ma5domPrimary);
                    }
                    else if(ma5domen.get(i).age.equals("6")) {
                        ma5domPrimary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().deleteMa5dom(ma5domPrimary);
                    }
                }
                Toast.makeText(context, "Excel file saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(context, "Error saving file", Toast.LENGTH_SHORT).show();
            }
        }
        else if (code == Constants.PREPARATORY_CODE){
            fileName = "ترحيل أعدادي.xlsx";
            List<? extends Ma5dom> ma5domen = Ma5domFactory.getMa5domen(code , context);
            Row rowInsert;
            int counter = 1;
            for(int i=0 ; i<ma5domen.size() ; i++){
                if(ma5domen.get(i).age.equals("3")){
                    rowInsert = sheet.createRow(counter++);
                    rowInsert.createCell(0).setCellValue(ma5domen.get(i).name);
                    rowInsert.createCell(1).setCellValue(ma5domen.get(i).email);
                    rowInsert.createCell(2).setCellValue(ma5domen.get(i).address);
                    rowInsert.createCell(3).setCellValue(ma5domen.get(i).birth_date);
                    rowInsert.createCell(4).setCellValue(DatabaseBuilder.getDatabase(context).confessionFather_preparatoryDao().getConfessionFatherById(ma5domen.get(i).id_confession_father).name);
                    rowInsert.createCell(5).setCellValue(ma5domen.get(i).phone1);
                    rowInsert.createCell(6).setCellValue(ma5domen.get(i).phone2);
                    rowInsert.createCell(7).setCellValue(ma5domen.get(i).extra_data);
                }
            }
            // Save to Documents directory
            File directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            File file = new File(directory, fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
                workbook.close();

                Ma5dom_preparatory ma5domPreparatory = new Ma5dom_preparatory();
                for(int i =0 ; i< ma5domen.size() ; i++){
                    if(ma5domen.get(i).age.equals("1")) {
                        ma5domPreparatory.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domPreparatory.name = ma5domen.get(i).name;
                        ma5domPreparatory.age = "2";
                        ma5domPreparatory.email = ma5domen.get(i).email;
                        ma5domPreparatory.address = ma5domen.get(i).address;
                        ma5domPreparatory.birth_date = ma5domen.get(i).birth_date;
                        ma5domPreparatory.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domPreparatory.extra_data = ma5domen.get(i).extra_data;
                        ma5domPreparatory.phone1 = ma5domen.get(i).phone1;
                        ma5domPreparatory.phone2 = ma5domen.get(i).phone2;
                        ma5domPreparatory.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().updateMa5dom(ma5domPreparatory);
                    }
                    else if(ma5domen.get(i).age.equals("2")) {
                        ma5domPreparatory.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domPreparatory.name = ma5domen.get(i).name;
                        ma5domPreparatory.age = "3";
                        ma5domPreparatory.email = ma5domen.get(i).email;
                        ma5domPreparatory.address = ma5domen.get(i).address;
                        ma5domPreparatory.birth_date = ma5domen.get(i).birth_date;
                        ma5domPreparatory.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domPreparatory.extra_data = ma5domen.get(i).extra_data;
                        ma5domPreparatory.phone1 = ma5domen.get(i).phone1;
                        ma5domPreparatory.phone2 = ma5domen.get(i).phone2;
                        ma5domPreparatory.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().updateMa5dom(ma5domPreparatory);
                    }
                    else if(ma5domen.get(i).age.equals("3")) {
                        ma5domPreparatory.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().deleteMa5dom(ma5domPreparatory);
                    }
                }
                Toast.makeText(context, "Excel file saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(context, "Error saving file", Toast.LENGTH_SHORT).show();
            }
        }
        else if (code == Constants.SECONDARY_CODE){
            fileName = "ترحيل ثانوي.xlsx";
            List<? extends Ma5dom> ma5domen = Ma5domFactory.getMa5domen(code , context);
            Row rowInsert;
            int counter = 1;
            for(int i=0 ; i<ma5domen.size() ; i++){
                if(ma5domen.get(i).age.equals("3")){
                    rowInsert = sheet.createRow(counter++);
                    rowInsert.createCell(0).setCellValue(ma5domen.get(i).name);
                    rowInsert.createCell(1).setCellValue(ma5domen.get(i).email);
                    rowInsert.createCell(2).setCellValue(ma5domen.get(i).address);
                    rowInsert.createCell(3).setCellValue(ma5domen.get(i).birth_date);
                    rowInsert.createCell(4).setCellValue(DatabaseBuilder.getDatabase(context).confessionFather_secondaryDao().getConfessionFatherById(ma5domen.get(i).id_confession_father).name);
                    rowInsert.createCell(5).setCellValue(ma5domen.get(i).phone1);
                    rowInsert.createCell(6).setCellValue(ma5domen.get(i).phone2);
                    rowInsert.createCell(7).setCellValue(ma5domen.get(i).extra_data);
                }
            }
            // Save to Documents directory
            File directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            File file = new File(directory, fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
                workbook.close();

                Ma5dom_secondary ma5domSecondary = new Ma5dom_secondary();
                for(int i =0 ; i< ma5domen.size() ; i++){
                    if(ma5domen.get(i).age.equals("1")) {
                        ma5domSecondary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domSecondary.name = ma5domen.get(i).name;
                        ma5domSecondary.age = "2";
                        ma5domSecondary.email = ma5domen.get(i).email;
                        ma5domSecondary.address = ma5domen.get(i).address;
                        ma5domSecondary.birth_date = ma5domen.get(i).birth_date;
                        ma5domSecondary.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domSecondary.extra_data = ma5domen.get(i).extra_data;
                        ma5domSecondary.phone1 = ma5domen.get(i).phone1;
                        ma5domSecondary.phone2 = ma5domen.get(i).phone2;
                        ma5domSecondary.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().updateMa5dom(ma5domSecondary);
                    }
                    else if(ma5domen.get(i).age.equals("2")) {
                        ma5domSecondary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domSecondary.name = ma5domen.get(i).name;
                        ma5domSecondary.age = "3";
                        ma5domSecondary.email = ma5domen.get(i).email;
                        ma5domSecondary.address = ma5domen.get(i).address;
                        ma5domSecondary.birth_date = ma5domen.get(i).birth_date;
                        ma5domSecondary.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domSecondary.extra_data = ma5domen.get(i).extra_data;
                        ma5domSecondary.phone1 = ma5domen.get(i).phone1;
                        ma5domSecondary.phone2 = ma5domen.get(i).phone2;
                        ma5domSecondary.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().updateMa5dom(ma5domSecondary);
                    }
                    else if(ma5domen.get(i).age.equals("3")) {
                        ma5domSecondary.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().deleteMa5dom(ma5domSecondary);
                    }
                }
                Toast.makeText(context, "Excel file saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(context, "Error saving file", Toast.LENGTH_SHORT).show();
            }
        }
        else if (code == Constants.UNIVERSITYANDALUMNI_CODE){
            fileName = "ترحيل جامعة.xlsx";
            List<? extends Ma5dom> ma5domen = Ma5domFactory.getMa5domen(code , context);
            Row rowInsert;
            int counter = 1;
            for(int i=0 ; i<ma5domen.size() ; i++){
                if(ma5domen.get(i).age.equals("3")){
                    rowInsert = sheet.createRow(counter++);
                    rowInsert.createCell(0).setCellValue(ma5domen.get(i).name);
                    rowInsert.createCell(1).setCellValue(ma5domen.get(i).email);
                    rowInsert.createCell(2).setCellValue(ma5domen.get(i).address);
                    rowInsert.createCell(3).setCellValue(ma5domen.get(i).birth_date);
                    rowInsert.createCell(4).setCellValue(DatabaseBuilder.getDatabase(context).confessionFather_universityِAndAlumniDao().getConfessionFatherById(ma5domen.get(i).id_confession_father).name);
                    rowInsert.createCell(5).setCellValue(ma5domen.get(i).phone1);
                    rowInsert.createCell(6).setCellValue(ma5domen.get(i).phone2);
                    rowInsert.createCell(7).setCellValue(ma5domen.get(i).extra_data);
                }
            }
            // Save to Documents directory
            File directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
            if (!directory.exists()) {
                directory.mkdirs();
            }
            File file = new File(directory, fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
                workbook.close();

                Ma5dom_universityِAndAlumni ma5domUniversityِAndAlumni = new Ma5dom_universityِAndAlumni();
                for(int i =0 ; i< ma5domen.size() ; i++){
                    if(ma5domen.get(i).age.equals("1")) {
                        ma5domUniversityِAndAlumni.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domUniversityِAndAlumni.name = ma5domen.get(i).name;
                        ma5domUniversityِAndAlumni.age = "2";
                        ma5domUniversityِAndAlumni.email = ma5domen.get(i).email;
                        ma5domUniversityِAndAlumni.address = ma5domen.get(i).address;
                        ma5domUniversityِAndAlumni.birth_date = ma5domen.get(i).birth_date;
                        ma5domUniversityِAndAlumni.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domUniversityِAndAlumni.extra_data = ma5domen.get(i).extra_data;
                        ma5domUniversityِAndAlumni.phone1 = ma5domen.get(i).phone1;
                        ma5domUniversityِAndAlumni.phone2 = ma5domen.get(i).phone2;
                        ma5domUniversityِAndAlumni.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().updateMa5dom(ma5domUniversityِAndAlumni);
                    }
                    else if(ma5domen.get(i).age.equals("2")) {
                        ma5domUniversityِAndAlumni.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domUniversityِAndAlumni.name = ma5domen.get(i).name;
                        ma5domUniversityِAndAlumni.age = "3";
                        ma5domUniversityِAndAlumni.email = ma5domen.get(i).email;
                        ma5domUniversityِAndAlumni.address = ma5domen.get(i).address;
                        ma5domUniversityِAndAlumni.birth_date = ma5domen.get(i).birth_date;
                        ma5domUniversityِAndAlumni.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domUniversityِAndAlumni.extra_data = ma5domen.get(i).extra_data;
                        ma5domUniversityِAndAlumni.phone1 = ma5domen.get(i).phone1;
                        ma5domUniversityِAndAlumni.phone2 = ma5domen.get(i).phone2;
                        ma5domUniversityِAndAlumni.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().updateMa5dom(ma5domUniversityِAndAlumni);
                    }
                    else if(ma5domen.get(i).age.equals("3")) {
                        ma5domUniversityِAndAlumni.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domUniversityِAndAlumni.name = ma5domen.get(i).name;
                        ma5domUniversityِAndAlumni.age = "4";
                        ma5domUniversityِAndAlumni.email = ma5domen.get(i).email;
                        ma5domUniversityِAndAlumni.address = ma5domen.get(i).address;
                        ma5domUniversityِAndAlumni.birth_date = ma5domen.get(i).birth_date;
                        ma5domUniversityِAndAlumni.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domUniversityِAndAlumni.extra_data = ma5domen.get(i).extra_data;
                        ma5domUniversityِAndAlumni.phone1 = ma5domen.get(i).phone1;
                        ma5domUniversityِAndAlumni.phone2 = ma5domen.get(i).phone2;
                        ma5domUniversityِAndAlumni.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().updateMa5dom(ma5domUniversityِAndAlumni);
                    }
                    else if(ma5domen.get(i).age.equals("4")) {
                        ma5domUniversityِAndAlumni.id_ma5dom = ma5domen.get(i).id_ma5dom;
                        ma5domUniversityِAndAlumni.name = ma5domen.get(i).name;
                        ma5domUniversityِAndAlumni.age = "خريج";
                        ma5domUniversityِAndAlumni.email = ma5domen.get(i).email;
                        ma5domUniversityِAndAlumni.address = ma5domen.get(i).address;
                        ma5domUniversityِAndAlumni.birth_date = ma5domen.get(i).birth_date;
                        ma5domUniversityِAndAlumni.id_confession_father = ma5domen.get(i).id_confession_father;
                        ma5domUniversityِAndAlumni.extra_data = ma5domen.get(i).extra_data;
                        ma5domUniversityِAndAlumni.phone1 = ma5domen.get(i).phone1;
                        ma5domUniversityِAndAlumni.phone2 = ma5domen.get(i).phone2;
                        ma5domUniversityِAndAlumni.photo = ma5domen.get(i).photo;
                        DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().updateMa5dom(ma5domUniversityِAndAlumni);
                    }
                }
                Toast.makeText(context, "Excel file saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(context, "Error saving file", Toast.LENGTH_SHORT).show();
            }
        }
    }

///////////////////////////////////////////////////////////


}
