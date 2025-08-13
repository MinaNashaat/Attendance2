package com.mina.attendance;

import android.content.Context;

import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.preparatory.Ma5dom_preparatory;
import com.mina.attendance.Database.primary.Ma5dom_primary;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Database.secondary.Ma5dom_secondary;
import com.mina.attendance.Database.universityِAndAlumni.Ma5dom_universityِAndAlumni;

import java.util.ArrayList;
import java.util.List;

public class Ma5domFactory {

    public static List<? extends Ma5dom> getMa5domByID(int code , int id , Context context){
        List<Ma5dom> ma5dom = new ArrayList<>();
        if(code == Constants.NURSERY_CODE){
            try{

                ma5dom.add(DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().getMa5domById(id));
                return  ma5dom;
            }catch (Exception e){
                Ma5dom tempMa5dom = new Ma5dom_nursery();
                    tempMa5dom.id_ma5dom = id;
                    tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domAgeByID(id);
                    tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domAddressByID(id);
                    tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domBirthDateByID(id);
                    tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domEmailByID(id);
                    tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domExtraDataByID(id);
                    tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domConfessionFatherIDByID(id);
                    tempMa5dom.photo = new byte[0];
                    tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domNameByID(id);
                    ma5dom.add(tempMa5dom);
                return ma5dom;
            }
        }
        else if(code == Constants.PRIMARY_CODE){
            try{
                ma5dom.add(DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().getMa5domById(id));
                return  ma5dom;
            }catch (Exception e){
                Ma5dom tempMa5dom = new Ma5dom_primary();
                tempMa5dom.id_ma5dom = id;
                tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domAgeByID(id);
                tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domAddressByID(id);
                tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domBirthDateByID(id);
                tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domEmailByID(id);
                tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domExtraDataByID(id);
                tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domConfessionFatherIDByID(id);
                tempMa5dom.photo = new byte[0];
                tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domNameByID(id);
                ma5dom.add(tempMa5dom);
                return ma5dom;
            }
        }
        else if(code == Constants.PREPARATORY_CODE){
            try{
                ma5dom.add(DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().getMa5domById(id));
                return  ma5dom;
            }catch (Exception e){
                Ma5dom tempMa5dom = new Ma5dom_preparatory();
                tempMa5dom.id_ma5dom = id;
                tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domAgeByID(id);
                tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domAddressByID(id);
                tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domBirthDateByID(id);
                tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domEmailByID(id);
                tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domExtraDataByID(id);
                tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domConfessionFatherIDByID(id);
                tempMa5dom.photo = new byte[0];
                tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domNameByID(id);
                ma5dom.add(tempMa5dom);
                return ma5dom;
            }
        }
        else if(code == Constants.SECONDARY_CODE){
            try{
                ma5dom.add(DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().getMa5domById(id));
                return  ma5dom;
            }catch (Exception e){
                Ma5dom tempMa5dom = new Ma5dom_secondary();
                tempMa5dom.id_ma5dom = id;
                tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domAgeByID(id);
                tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domAddressByID(id);
                tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domBirthDateByID(id);
                tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domEmailByID(id);
                tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domExtraDataByID(id);
                tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domConfessionFatherIDByID(id);
                tempMa5dom.photo = new byte[0];
                tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domNameByID(id);
                ma5dom.add(tempMa5dom);
                return ma5dom;
            }
        }
        else if(code == Constants.UNIVERSITYANDALUMNI_CODE){
            try{
                ma5dom.add(DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().getMa5domById(id));
                return  ma5dom;
            }catch (Exception e){
                Ma5dom tempMa5dom = new Ma5dom_universityِAndAlumni();
                tempMa5dom.id_ma5dom = id;
                tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domAgeByID(id);
                tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domAddressByID(id);
                tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domBirthDateByID(id);
                tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domEmailByID(id);
                tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domExtraDataByID(id);
                tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domConfessionFatherIDByID(id);
                tempMa5dom.photo = new byte[0];
                tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domNameByID(id);
                ma5dom.add(tempMa5dom);
                return ma5dom;
            }
        }
        return ma5dom;
    }

    public static List<? extends Ma5dom> getMa5domen(int code , Context context) {
        if(code == Constants.NURSERY_CODE){
            try{
                return  DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().getAllMa5doms();
            }catch (Exception e){
            List< Ma5dom> ma5domen = new ArrayList<>();
            List<Integer> Ma5domenIDs = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetAllIDs();
            Ma5dom tempMa5dom = new Ma5dom_nursery();
            for (int i=0 ; i< Ma5domenIDs.size() ; i++){
                tempMa5dom.id_ma5dom = Ma5domenIDs.get(i);
                tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domAgeByID(Ma5domenIDs.get(i));
                tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domAddressByID(Ma5domenIDs.get(i));
                tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domBirthDateByID(Ma5domenIDs.get(i));
                tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domEmailByID(Ma5domenIDs.get(i)).toString();
                tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domExtraDataByID(Ma5domenIDs.get(i));
                tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domConfessionFatherIDByID(Ma5domenIDs.get(i));
                tempMa5dom.photo = new byte[0];
                tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().GetMa5domNameByID(Ma5domenIDs.get(i));
                ma5domen.add(tempMa5dom);
            }
            return ma5domen;
            }
        }
        else if(code == Constants.PRIMARY_CODE){
            try{
                return  DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().getAllMa5doms();
            }catch (Exception e){
                List< Ma5dom> ma5domen = new ArrayList<>();
                List<Integer> Ma5domenIDs = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetAllIDs();
                Ma5dom tempMa5dom = new Ma5dom_primary();
                for (int i=0 ; i< Ma5domenIDs.size() ; i++){
                    tempMa5dom.id_ma5dom = Ma5domenIDs.get(i);
                    tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domAgeByID(Ma5domenIDs.get(i));
                    tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domAddressByID(Ma5domenIDs.get(i));
                    tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domBirthDateByID(Ma5domenIDs.get(i));
                    tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domEmailByID(Ma5domenIDs.get(i)).toString();
                    tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domExtraDataByID(Ma5domenIDs.get(i));
                    tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domConfessionFatherIDByID(Ma5domenIDs.get(i));
                    tempMa5dom.photo = new byte[0];
                    tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().GetMa5domNameByID(Ma5domenIDs.get(i));
                    ma5domen.add(tempMa5dom);
                }
                return ma5domen;
            }
        }
        else if(code == Constants.PREPARATORY_CODE){
            try{
                return DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().getAllMa5doms();
            }catch (Exception e){
                List< Ma5dom> ma5domen = new ArrayList<>();
                List<Integer> Ma5domenIDs = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetAllIDs();
                Ma5dom tempMa5dom = new Ma5dom_preparatory();
                for (int i=0 ; i< Ma5domenIDs.size() ; i++){
                    tempMa5dom.id_ma5dom = Ma5domenIDs.get(i);
                    tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domAgeByID(Ma5domenIDs.get(i));
                    tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domAddressByID(Ma5domenIDs.get(i));
                    tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domBirthDateByID(Ma5domenIDs.get(i));
                    tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domEmailByID(Ma5domenIDs.get(i)).toString();
                    tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domExtraDataByID(Ma5domenIDs.get(i));
                    tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domConfessionFatherIDByID(Ma5domenIDs.get(i));
                    tempMa5dom.photo = new byte[0];
                    tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().GetMa5domNameByID(Ma5domenIDs.get(i));
                    ma5domen.add(tempMa5dom);
                }
                return ma5domen;
            }
        }
        else if(code == Constants.SECONDARY_CODE){
            try {
                return  DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().getAllMa5doms();
            }catch (Exception e){
                List< Ma5dom> ma5domen = new ArrayList<>();
                List<Integer> Ma5domenIDs = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetAllIDs();
                Ma5dom tempMa5dom = new Ma5dom_secondary();
                for (int i=0 ; i< Ma5domenIDs.size() ; i++){
                    tempMa5dom.id_ma5dom = Ma5domenIDs.get(i);
                    tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domAgeByID(Ma5domenIDs.get(i));
                    tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domAddressByID(Ma5domenIDs.get(i));
                    tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domBirthDateByID(Ma5domenIDs.get(i));
                    tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domEmailByID(Ma5domenIDs.get(i)).toString();
                    tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domExtraDataByID(Ma5domenIDs.get(i));
                    tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domConfessionFatherIDByID(Ma5domenIDs.get(i));
                    tempMa5dom.photo = new byte[0];
                    tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().GetMa5domNameByID(Ma5domenIDs.get(i));
                    ma5domen.add(tempMa5dom);
                }
                return ma5domen;
            }
        }
        else if(code == Constants.UNIVERSITYANDALUMNI_CODE){
            try{
                return  DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().getAllMa5doms();
            }catch (Exception e){
                List< Ma5dom> ma5domen = new ArrayList<>();
                List<Integer> Ma5domenIDs = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetAllIDs();
                Ma5dom tempMa5dom = new Ma5dom_universityِAndAlumni();
                for (int i=0 ; i< Ma5domenIDs.size() ; i++){
                    tempMa5dom.id_ma5dom = Ma5domenIDs.get(i);
                    tempMa5dom.age = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domAgeByID(Ma5domenIDs.get(i));
                    tempMa5dom.address = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domAddressByID(Ma5domenIDs.get(i));
                    tempMa5dom.birth_date = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domBirthDateByID(Ma5domenIDs.get(i));
                    tempMa5dom.email = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domEmailByID(Ma5domenIDs.get(i)).toString();
                    tempMa5dom.extra_data = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domExtraDataByID(Ma5domenIDs.get(i));
                    tempMa5dom.id_confession_father = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domConfessionFatherIDByID(Ma5domenIDs.get(i));
                    tempMa5dom.photo = new byte[0];
                    tempMa5dom.name = DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().GetMa5domNameByID(Ma5domenIDs.get(i));
                    ma5domen.add(tempMa5dom);
                }
                return ma5domen;
            }
        }

        return new ArrayList<>();
    }
    public static List<? extends Ma5dom> search(String name , int code , Context context) {
        int id;
        try{
            id = Integer.parseInt(name);
            if(code == Constants.NURSERY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().getMa5domListById(id);
            else if(code == Constants.PRIMARY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().getMa5domListById(id);
            else if(code == Constants.PREPARATORY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().getMa5domListById(id);
            else if(code == Constants.SECONDARY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().getMa5domListById(id);
            else if(code == Constants.UNIVERSITYANDALUMNI_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().getMa5domListById(id);
            return new ArrayList<>();
        }catch (Exception e){
            if(code == Constants.NURSERY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().search(name);
            else if(code == Constants.PRIMARY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().search(name);
            else if(code == Constants.PREPARATORY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().search(name);
            else if(code == Constants.SECONDARY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().search(name);
            else if(code == Constants.UNIVERSITYANDALUMNI_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().search(name);
            return new ArrayList<>();
        }
    }
    public static List<? extends Ma5dom> searchByName(String name , int code , Context context) {
            if(code == Constants.NURSERY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_nurseryDao().search(name);
            else if(code == Constants.PRIMARY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_primaryDao().search(name);
            else if(code == Constants.PREPARATORY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_preparatoryDao().search(name);
            else if(code == Constants.SECONDARY_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_secondaryDao().search(name);
            else if(code == Constants.UNIVERSITYANDALUMNI_CODE)
                return  DatabaseBuilder.getDatabase(context).ma5dom_universityِAndAlumniDao().search(name);
            return new ArrayList<>();
    }
}
