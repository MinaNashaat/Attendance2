package com.mina.attendance;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.OpenableColumns;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.mina.attendance.ConfessionFatherProxy.ConfessionFatherProxy;
import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.nursery.Ma5dom_nursery;
import com.mina.attendance.Database.preparatory.Ma5dom_preparatory;
import com.mina.attendance.Database.primary.Ma5dom_primary;
import com.mina.attendance.Database.secondary.Ma5dom_secondary;
import com.mina.attendance.Database.universityِAndAlumni.Ma5dom_universityِAndAlumni;
import com.mina.attendance.Ma5domProxy.Ma5domProxy;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends BaseActivity {

    Button AttendanceregistrationBTN;
    Button addMa5domBTN;
    Button SheetBTN;
    Button BirthdaysBTN;
    Button TarheelBTN;
    Button importBTN;
    Button RegularMa5domenBTN;
    Button attendanceBTN;
    Ma5domProxy ma5domProxy;
    ActivityResultLauncher<Intent> filePickerLauncher;
    int stage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        init();
        AdView adView = findViewById(R.id.adViewHome);
        MobileAds.initialize(this, initializationStatus -> {});

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);


        AttendanceregistrationBTN.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this , AttendanceRegistrationActivity.class);
            intent.putExtra("stage" , stage);
            startActivity(intent);
            checkAndShowAd();
        });
        addMa5domBTN.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this , AddMa5domActivity.class);
            intent.putExtra("stage" , stage);
            startActivity(intent);
            checkAndShowAd();
        });
        SheetBTN.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this , SheetActivity.class);
            intent.putExtra("stage" , stage);
            startActivity(intent);
            checkAndShowAd();
        });
        BirthdaysBTN.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this , BirthdaysActivity.class);
            intent.putExtra("stage" , stage);
            startActivity(intent);
            checkAndShowAd();
        });
        attendanceBTN.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this , AttendanceActivity.class);
            intent.putExtra("stage" , stage);
            startActivity(intent);
            checkAndShowAd();
        });

        TarheelBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(HomeActivity.this);
                alertDialog.setTitle("ترحيل دفعة")
                        .setMessage("بعد قيامك بهذه العملية سيتم تحديث عمر المخدومين بمقدار سنة و سيتم تحميل ملف ببيانات المخدومين الذين سينتقلون الي مرحلة جديدة و سيتم حذف بياناتهم من البرنامج الا اذا كانوا خريجين. و لا يمكنك التراجع عن هذه العملية. هل ترغب في الأستمرار ؟")
                        .setCancelable(true)
                        .setPositiveButton("نعم", (dialogInterface, i) -> ma5domProxy.TarheelDof3a(stage , HomeActivity.this))
                        .setNegativeButton("لا", (dialogInterface, i) -> dialogInterface.dismiss())
                        .create()
                        .show();
            }
        });

        importBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                importDof3a();
            }
        });
        RegularMa5domenBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this , RegularMa5domenActivity.class);
                intent.putExtra("stage" , stage);
                startActivity(intent);
                checkAndShowAd();
            }
        });

    }
    public void importDof3a(){
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
        alertDialog.setTitle("أستيراد دفعة")
                .setMessage("عند استيراد دفعة يجب أن تكون البيانات في شكل هذا الملف لتجنب أي خطأ أو فقدان في البيانات")
                .setCancelable(true)
                .setPositiveButton("تنزيل الملف", (dialogInterface, i) -> {


                    String fileName = "شكل البيانات.xlsx";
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

                    File directory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
                    if (!directory.exists()) {
                        directory.mkdirs();
                    }
                    File file = new File(directory, fileName);
                    try (FileOutputStream fos = new FileOutputStream(file)) {
                        workbook.write(fos);
                        workbook.close();
                        Toast.makeText(HomeActivity.this , "Excel file saved at: " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
                    }
                    catch (Exception e){
                        Toast.makeText(HomeActivity.this , "حدث خطأ أثناء تنزيل الملف" , Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("استيراد", (dialogInterface, i) ->  openFilePicker())
                .create()
                .show();
    }
    private void openFilePicker() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"); // Excel MIME type
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        filePickerLauncher.launch(intent);
    }
    private String getFileName(Uri uri) {
        String result = null;
        if (uri.getScheme().equals("content")) {
            try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                }
            }
        }
        return result != null ? result : uri.getPath();
    }

    private void readExcelFile(Uri uri) {
        List<String> names = new ArrayList<>();
        List<String> emails = new ArrayList<>();
        List<String> addresses = new ArrayList<>();
        List<String> DOB = new ArrayList<>();
        List<String> ConfessionFathers = new ArrayList<>();
        List<String> phone1 = new ArrayList<>();
        List<String> phone2 = new ArrayList<>();
        List<String> notes = new ArrayList<>();


        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            Workbook workbook = new XSSFWorkbook(inputStream);
            Sheet sheet = workbook.getSheetAt(0); // Read first sheet

            StringBuilder excelData = new StringBuilder();
            int numberOfRows = sheet.getLastRowNum();
//            for (Row row : sheet) {
            for(int i=1 ; i <= numberOfRows ; i++)  {
                StringBuilder rowData = new StringBuilder();
                int lastCellNum = sheet.getRow(i).getLastCellNum(); // Get last used cell number
                if(lastCellNum!=8){
                    Toast.makeText(this, "this colums of file is not correct", Toast.LENGTH_SHORT).show();
                }
                for (int cellIndex = 0; cellIndex < lastCellNum; cellIndex++) {
                    Cell cell = sheet.getRow(i).getCell(cellIndex, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK); // Ensures no missing cells
                    if(cellIndex == 0){
                        names.add(getCellValue(cell));
                    }
                    else if(cellIndex == 1){
                        emails.add(getCellValue(cell));
                    }
                    else if(cellIndex == 2){
                        addresses.add(getCellValue(cell));
                    }
                    else if(cellIndex == 3){
                        DOB.add(getCellValue(cell));
                    }
                    else if(cellIndex == 4){
                        ConfessionFathers.add(getCellValue(cell));
                    }
                    else if(cellIndex == 5){
                        phone1.add(getCellValue(cell));
                    }
                    else if(cellIndex == 6){
                        phone2.add(getCellValue(cell));
                    }
                    else if(cellIndex == 7){
                        notes.add(getCellValue(cell));
                    }
                    rowData.append(getCellValue(cell)).append(" | ");
                }

                excelData.append(rowData).append("\n");
            }

            workbook.close();
            inputStream.close();



//            textViewFileName.append("\n\nData:\n" + excelData.toString()); // Show data in UI
            if(stage == Constants.NURSERY_CODE){
                ConfessionFatherProxy confessionFatherProxy = new ConfessionFatherProxy();
                for(int i = 0 ; i< ConfessionFathers.size();i++){
                    confessionFatherProxy.AddConfessionFather(ConfessionFathers.get(i) ,stage , HomeActivity.this);
                }
                for(int i=0 ; i< numberOfRows ; i++){
                    Ma5dom_nursery ma5dom = new Ma5dom_nursery();
                    ma5dom.name = names.get(i);
                    ma5dom.email = emails.get(i);
                    ma5dom.address = addresses.get(i);
                    ma5dom.birth_date = DOB.get(i);
                    ma5dom.id_confession_father = DatabaseBuilder.getDatabase(HomeActivity.this).confessionFather_nurseryDao().getIDConfessionFatherByName(ConfessionFathers.get(i));
                    ma5dom.phone1 = phone1.get(i);
                    ma5dom.phone2 = phone2.get(i);
                    ma5dom.extra_data = notes.get(i);
                    ma5dom.age = "1";
                    DatabaseBuilder.getDatabase(HomeActivity.this).ma5dom_nurseryDao().insertMa5dom(ma5dom);

                }
            }
            else if(stage == Constants.PRIMARY_CODE){
                ConfessionFatherProxy confessionFatherProxy = new ConfessionFatherProxy();
                for(int i = 0 ; i< ConfessionFathers.size();i++){
                    confessionFatherProxy.AddConfessionFather(ConfessionFathers.get(i) ,stage , HomeActivity.this);
                }
                for(int i=0 ; i< numberOfRows ; i++){
                    Ma5dom_primary ma5dom = new Ma5dom_primary();
                    ma5dom.name = names.get(i);
                    ma5dom.email = emails.get(i);
                    ma5dom.address = addresses.get(i);
                    ma5dom.birth_date = DOB.get(i);
                    ma5dom.id_confession_father = DatabaseBuilder.getDatabase(HomeActivity.this).confessionFather_primaryDao().getIDConfessionFatherByName(ConfessionFathers.get(i));
                    ma5dom.phone1 = phone1.get(i);
                    ma5dom.phone2 = phone2.get(i);
                    ma5dom.extra_data = notes.get(i);
                    ma5dom.age = "1";
                    DatabaseBuilder.getDatabase(HomeActivity.this).ma5dom_primaryDao().insertMa5dom(ma5dom);
                }
            }
            else if(stage == Constants.PREPARATORY_CODE){
                ConfessionFatherProxy confessionFatherProxy = new ConfessionFatherProxy();
                for(int i = 0 ; i< ConfessionFathers.size();i++){
                    confessionFatherProxy.AddConfessionFather(ConfessionFathers.get(i) ,stage , HomeActivity.this);
                }
                for(int i=0 ; i< numberOfRows ; i++){
                    Ma5dom_preparatory ma5dom = new Ma5dom_preparatory();
                    ma5dom.name = names.get(i);
                    ma5dom.email = emails.get(i);
                    ma5dom.address = addresses.get(i);
                    ma5dom.birth_date = DOB.get(i);
                    ma5dom.id_confession_father = DatabaseBuilder.getDatabase(HomeActivity.this).confessionFather_preparatoryDao().getIDConfessionFatherByName(ConfessionFathers.get(i));
                    ma5dom.phone1 = phone1.get(i);
                    ma5dom.phone2 = phone2.get(i);
                    ma5dom.extra_data = notes.get(i);
                    ma5dom.age = "1";
                    DatabaseBuilder.getDatabase(HomeActivity.this).ma5dom_preparatoryDao().insertMa5dom(ma5dom);
                }
            }
            else if(stage == Constants.SECONDARY_CODE){
                ConfessionFatherProxy confessionFatherProxy = new ConfessionFatherProxy();
                for(int i = 0 ; i< ConfessionFathers.size();i++){
                    confessionFatherProxy.AddConfessionFather(ConfessionFathers.get(i) ,stage , HomeActivity.this);
                }
                for(int i=0 ; i< numberOfRows ; i++){
                    Ma5dom_secondary ma5dom = new Ma5dom_secondary();
                    ma5dom.name = names.get(i);
                    ma5dom.email = emails.get(i);
                    ma5dom.address = addresses.get(i);
                    ma5dom.birth_date = DOB.get(i);
                    ma5dom.id_confession_father = DatabaseBuilder.getDatabase(HomeActivity.this).confessionFather_secondaryDao().getIDConfessionFatherByName(ConfessionFathers.get(i));
                    ma5dom.phone1 = phone1.get(i);
                    ma5dom.phone2 = phone2.get(i);
                    ma5dom.extra_data = notes.get(i);
                    ma5dom.age = "1";
                    DatabaseBuilder.getDatabase(HomeActivity.this).ma5dom_secondaryDao().insertMa5dom(ma5dom);
                }
            }
            else if(stage == Constants.UNIVERSITYANDALUMNI_CODE){
                ConfessionFatherProxy confessionFatherProxy = new ConfessionFatherProxy();
                for(int i = 0 ; i< ConfessionFathers.size();i++){
                    confessionFatherProxy.AddConfessionFather(ConfessionFathers.get(i) ,stage , HomeActivity.this);
                }
                for(int i=0 ; i< numberOfRows ; i++){
                    Ma5dom_universityِAndAlumni ma5dom = new Ma5dom_universityِAndAlumni();
                    ma5dom.name = names.get(i);
                    ma5dom.email = emails.get(i);
                    ma5dom.address = addresses.get(i);
                    ma5dom.birth_date = DOB.get(i);
                    ma5dom.id_confession_father = DatabaseBuilder.getDatabase(HomeActivity.this).confessionFather_universityِAndAlumniDao().getIDConfessionFatherByName(ConfessionFathers.get(i));
                    ma5dom.phone1 = phone1.get(i);
                    ma5dom.phone2 = phone2.get(i);
                    ma5dom.extra_data = notes.get(i);
                    ma5dom.age = "1";
                    DatabaseBuilder.getDatabase(HomeActivity.this).ma5dom_universityِAndAlumniDao().insertMa5dom(ma5dom);
                }
            }

        } catch (Exception e) {
        }
    }


    private String getCellValue(Cell cell) {
        if (cell == null || cell.getCellType() == CellType.BLANK) {
            return ""; // Ensure "null" is appended for empty cells
        }

        switch (cell.getCellType()) {
            case STRING:
                String strValue = cell.getStringCellValue().trim();
                return strValue.isEmpty() ? "null" : strValue; // Ensure empty strings are also "null"
            case NUMERIC:
                return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "null"; // Ensures any unknown type is treated as "null"
        }
    }

    void init(){
        stage  = getIntent().getIntExtra("stage" , 0);
        AttendanceregistrationBTN = findViewById(R.id.AttendanceregistrationBTN);
        addMa5domBTN = findViewById(R.id.addMa5domBTN);
        SheetBTN = findViewById(R.id.SheetBTN);
        attendanceBTN = findViewById(R.id.attendanceBTN);
        BirthdaysBTN = findViewById(R.id.BirthdaysBTN);
        TarheelBTN = findViewById(R.id.TarheelBTN);
        importBTN = findViewById(R.id.importBTN);
        RegularMa5domenBTN = findViewById(R.id.RegularMa5domenBTN);
        ma5domProxy = new Ma5domProxy();
        filePickerLauncher =registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                Uri uri = result.getData().getData();
                String fileName = getFileName(uri);
//                textViewFileName.setText("Selected File: " + fileName);
                readExcelFile(uri);
            }
        });
    }
}