package com.mina.attendance;

import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.textfield.TextInputEditText;
import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.schema.Ma5dom;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SheetActivity extends BaseActivity{

    RecyclerView SheetRecycler;
    int stage;
    TextInputEditText NameSheet;
    Button DownloadSheet;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sheet);
        init();

        AdView adView = findViewById(R.id.adViewSheet);
        MobileAds.initialize(this, initializationStatus -> {});

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

        NameSheet.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {


            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(!NameSheet.getText().toString().equals("")){
                    List<? extends Ma5dom> Ma5domenList = Ma5domFactory.searchByName(NameSheet.getText().toString() , stage , SheetActivity.this);
                    SheetAdapter adapter = new SheetAdapter(SheetActivity.this, Ma5domenList , stage,()->{
                        checkAndShowAd();
                    });
                    SheetRecycler.setLayoutManager(new LinearLayoutManager(SheetActivity.this));
                    SheetRecycler.setAdapter(adapter);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                if(NameSheet.getText().toString().equals("")){
                    List<? extends Ma5dom> Ma5domenList = Ma5domFactory.getMa5domen(stage , SheetActivity.this);
                    SheetAdapter adapter = new SheetAdapter(SheetActivity.this, Ma5domenList , stage,()->{
                        checkAndShowAd();
                    });
                    SheetRecycler.setLayoutManager(new LinearLayoutManager(SheetActivity.this));
                    SheetRecycler.setAdapter(adapter);
                }
            }
        });
        List<? extends Ma5dom> Ma5domenList = Ma5domFactory.getMa5domen(stage , this);
        SheetAdapter adapter = new SheetAdapter(this, Ma5domenList , stage,()->{
            checkAndShowAd();
        });
        SheetRecycler.setLayoutManager(new LinearLayoutManager(this));
        SheetRecycler.setAdapter(adapter);
        DownloadSheet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fileName;
                if(stage==Constants.NURSERY_CODE)
                    fileName = "كشف حضانة.xlsx";
                else if(stage==Constants.PRIMARY_CODE)
                    fileName = "كشف ابتدائي.xlsx";
                else if(stage==Constants.PREPARATORY_CODE)
                    fileName = "كشف اعدادي.xlsx";
                else if(stage==Constants.SECONDARY_CODE)
                    fileName = "كشف ثانوي.xlsx";
                else if(stage==Constants.UNIVERSITYANDALUMNI_CODE)
                    fileName = "كشف جامعة و خريجين.xlsx";
                else
                    fileName= "الكشف.xlsx";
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

                List<? extends Ma5dom> ma5domen = Ma5domFactory.getMa5domen(stage , SheetActivity.this);
                Row rowInsert;
                int counter = 1;
                for(int i=0 ; i<ma5domen.size() ; i++){
                        rowInsert = sheet.createRow(counter++);
                        rowInsert.createCell(0).setCellValue(ma5domen.get(i).name);
                        rowInsert.createCell(1).setCellValue(ma5domen.get(i).email);
                        rowInsert.createCell(2).setCellValue(ma5domen.get(i).address);
                        rowInsert.createCell(3).setCellValue(ma5domen.get(i).birth_date);
                        rowInsert.createCell(4).setCellValue(DatabaseBuilder.getDatabase(SheetActivity.this).confessionFather_nurseryDao().getConfessionFatherById(ma5domen.get(i).id_confession_father).name);
                        rowInsert.createCell(5).setCellValue(ma5domen.get(i).phone1);
                        rowInsert.createCell(6).setCellValue(ma5domen.get(i).phone2);
                        rowInsert.createCell(7).setCellValue(ma5domen.get(i).extra_data);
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
                    Toast.makeText(SheetActivity.this, "Excel file saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(SheetActivity.this, "Error saving file", Toast.LENGTH_SHORT).show();
                }
                checkAndShowAd();
            }
        });
    }
    void init(){
        SheetRecycler = findViewById(R.id.SheetRecycler);
        NameSheet = findViewById(R.id.NameSheet);
        DownloadSheet = findViewById(R.id.DownloadSheet);
        stage = getIntent().getIntExtra("stage" , 0);
    }
}