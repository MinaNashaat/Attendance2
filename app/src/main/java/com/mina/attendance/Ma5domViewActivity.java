package com.mina.attendance;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.mina.attendance.ConfessionFatherProxy.ConfessionFatherProxy;
import com.mina.attendance.Database.schema.ConfessionFather;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Ma5domProxy.Ma5domProxy;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Ma5domViewActivity extends BaseActivity {

    TextInputEditText editTextName_ma5dom_view;
    TextInputEditText editTextEmail_ma5dom_view;
    TextInputEditText editTextAddress_ma5dom_view;
    TextInputEditText date_input_ma5dom_view;
    TextInputEditText editTextnotes_ma5dom_view;
    TextInputEditText editTextPhone1_ma5dom_view;
    TextInputEditText editTextPhone2_ma5dom_view;
    TextInputLayout calendar_ma5dom_view;
    ImageView Ma5domIV_ma5dom_view;
    ImageView OpenCameraIV_ma5dom_view;
    ImageView BrowseGalleryIV_ma5dom_view;
    ImageView DeletePhotoIV_ma5dom_view;
    Spinner age_spinner_ma5dom_view;
    Spinner Confession_father_spinner_ma5dom_view;
    Button addMa5domBTN_ma5dom_view;
    Button historyBTN_ma5dom_view;
    int stage;
    int id;
    Ma5domProxy ma5domProxy;
    private ActivityResultLauncher<Intent> activityResultLauncher;
    boolean containImage;
    Ma5dom ma5dom;
    List< ? extends ConfessionFather> confessionFathers;
    List<String> confessionFathersString;
    ConfessionFatherProxy confessionFatherProxy;
    List<String> AgeListString;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ma5dom_view);
        init();
        editTextName_ma5dom_view.setText(ma5dom.name);
        editTextEmail_ma5dom_view.setText(ma5dom.email);
        editTextAddress_ma5dom_view.setText(ma5dom.address);
        date_input_ma5dom_view.setText(ma5dom.birth_date);
        editTextnotes_ma5dom_view.setText(ma5dom.extra_data);
        editTextPhone1_ma5dom_view.setText(ma5dom.phone1);
        editTextPhone2_ma5dom_view.setText(ma5dom.phone2);
        if(ma5dom.photo.length == 0){
            Ma5domIV_ma5dom_view.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.baseline_person_24));
        }
        else{
            Ma5domIV_ma5dom_view.setImageBitmap(BitmapFactory.decodeByteArray(ma5dom.photo, 0, ma5dom.photo.length));
        }

        DeletePhotoIV_ma5dom_view.setOnClickListener(v -> {
            Ma5domIV_ma5dom_view.setImageDrawable(ContextCompat.getDrawable(Ma5domViewActivity.this, R.drawable.baseline_person_24));
            containImage = false;
            ma5dom.photo = new byte[0];
        });

        BrowseGalleryIV_ma5dom_view.setOnClickListener(v -> openImageChooser());

        OpenCameraIV_ma5dom_view.setOnClickListener(v -> {
            // Check and request camera permission
            if (ContextCompat.checkSelfPermission(Ma5domViewActivity.this, android.Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(Ma5domViewActivity.this,
                        new String[]{Manifest.permission.CAMERA}, Constants.CAMERA_PERMISSION_CODE);
            } else {
                openCamera();
            }
        });

        ArrayAdapter<String> confessionFathers_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, confessionFathersString);
        confessionFathers_adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Confession_father_spinner_ma5dom_view.setAdapter(confessionFathers_adapter);
        // Set the text in the Spinner
        String selectedConfessionFather = confessionFatherProxy.getConfessionFatherByID(ma5dom.id_confession_father , stage , this);
        int position = confessionFathersString.indexOf(selectedConfessionFather);
        if (position != -1) {
            Confession_father_spinner_ma5dom_view.setSelection(position); // Set the default selected item
        }

        ArrayAdapter<String> age_adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, AgeListString);
        age_adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        age_spinner_ma5dom_view.setAdapter(age_adapter);
        // Set the text in the Spinner
        String selectedAge = ma5dom.age;
        int position2 = AgeListString.indexOf(selectedAge);
        if (position2 != -1) {
            age_spinner_ma5dom_view.setSelection(position2); // Set the default selected item
        }

        calendar_ma5dom_view.setEndIconOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        addMa5domBTN_ma5dom_view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                byte[] byteArray;
                if(containImage){
                    Bitmap bitmap = ((BitmapDrawable) Ma5domIV_ma5dom_view.getDrawable()).getBitmap();
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, stream);
                    byteArray = stream.toByteArray();
                }
                else{
                    byteArray = new byte[0];
                }
                ma5domProxy.UpdateMa5dom(id,
                        editTextName_ma5dom_view.getText().toString() ,
                        age_spinner_ma5dom_view.getSelectedItem().toString(),
                        editTextEmail_ma5dom_view.getText().toString(),
                        editTextAddress_ma5dom_view.getText().toString(),
                        date_input_ma5dom_view.getText().toString(),
                        Confession_father_spinner_ma5dom_view.getSelectedItem().toString() ,
                        editTextnotes_ma5dom_view.getText().toString(),
                        stage,byteArray , containImage ,Ma5domViewActivity.this,
                        editTextPhone1_ma5dom_view.getText().toString() , editTextPhone2_ma5dom_view.getText().toString());
                checkAndShowAd();
            }
        });

        historyBTN_ma5dom_view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Ma5domViewActivity.this , AttendanceHistoryActivity.class);
                intent.putExtra("id" , id);
                intent.putExtra("stage" , stage);
                startActivity(intent);
                checkAndShowAd();
            }
        });

    }

    void init(){
        editTextName_ma5dom_view = findViewById(R.id.editTextName_ma5dom_view);
        editTextEmail_ma5dom_view = findViewById(R.id.editTextEmail_ma5dom_view);
        editTextAddress_ma5dom_view = findViewById(R.id.editTextAddress_ma5dom_view);
        editTextPhone1_ma5dom_view = findViewById(R.id.editTextPhone1_ma5dom_view);
        editTextPhone2_ma5dom_view = findViewById(R.id.editTextPhone2_ma5dom_view);
        date_input_ma5dom_view = findViewById(R.id.date_input_ma5dom_view);
        editTextnotes_ma5dom_view = findViewById(R.id.editTextnotes_ma5dom_view);
        Ma5domIV_ma5dom_view = findViewById(R.id.Ma5domIV_ma5dom_view);
        historyBTN_ma5dom_view = findViewById(R.id.historyBTN_ma5dom_view);
        OpenCameraIV_ma5dom_view = findViewById(R.id.OpenCameraIV_ma5dom_view);
        BrowseGalleryIV_ma5dom_view = findViewById(R.id.BrowseGalleryIV_ma5dom_view);
        DeletePhotoIV_ma5dom_view = findViewById(R.id.DeletePhotoIV_ma5dom_view);
        calendar_ma5dom_view = findViewById(R.id.calendar_ma5dom_view);
        age_spinner_ma5dom_view = findViewById(R.id.age_spinner_ma5dom_view);
        Confession_father_spinner_ma5dom_view = findViewById(R.id.Confession_father_spinner_ma5dom_view);
        addMa5domBTN_ma5dom_view = findViewById(R.id.addMa5domBTN_ma5dom_view);
        stage = getIntent().getIntExtra("stage" , 0);
        id = getIntent().getIntExtra("id" , 0);

        confessionFatherProxy = new ConfessionFatherProxy();
        confessionFathers = confessionFatherProxy.getConfessionFathers(stage , this);
        confessionFathersString = new ArrayList<>();
        confessionFathersString.add(Constants.CONFESSIONFATHER);
        for (int i=0 ; i < confessionFathers.size();i++){
            confessionFathersString.add(confessionFathers.get(i).name);
        }
        AgeListString = new ArrayList<>();
        AgeListString.add(Constants.CHOOSESTAGE);

        if(stage == Constants.NURSERY_CODE){
            AgeListString.add("1");
            AgeListString.add("2");
        }
        else if (stage == Constants.PRIMARY_CODE){
            AgeListString.add("1");
            AgeListString.add("2");
            AgeListString.add("3");
            AgeListString.add("4");
            AgeListString.add("5");
            AgeListString.add("6");
        }
        else if (stage == Constants.PREPARATORY_CODE){
            AgeListString.add("1");
            AgeListString.add("2");
            AgeListString.add("3");
        }
        else if (stage == Constants.SECONDARY_CODE){
            AgeListString.add("1");
            AgeListString.add("2");
            AgeListString.add("3");
        }
        else if (stage == Constants.UNIVERSITYANDALUMNI_CODE){
            AgeListString.add("1");
            AgeListString.add("2");
            AgeListString.add("3");
            AgeListString.add("4");
            AgeListString.add("خريج");
        }
        ma5domProxy = new Ma5domProxy();
        ma5dom = ma5domProxy.GetMa5domByID(id,stage,this);
        if(ma5dom.photo.length == 0)
            containImage = false;
        else
            containImage = true;
        activityResultLauncher = registerForActivityResult( new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();
                        if (selectedImageUri != null) {
                            try {
                                InputStream inputStream = getContentResolver().openInputStream(selectedImageUri);
                                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                                Ma5domIV_ma5dom_view.setImageBitmap(bitmap);
                                containImage = true;
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
        );
    }
    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(cameraIntent, Constants.REQUEST_IMAGE_CAPTURE);
        }
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == Constants.REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK) {
            if (data != null && data.getExtras() != null) {
                Bitmap imageBitmap = (Bitmap) data.getExtras().get("data");
                Ma5domIV_ma5dom_view.setImageBitmap(imageBitmap);
                containImage = true;
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == Constants.CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(this, "Camera permission is required to use this feature", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void showDatePicker() {
        // Get the current date
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Show DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    // Update the TextInputEditText with the selected date
                    String selectedDate = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    date_input_ma5dom_view.setText(selectedDate);
                },
                year, month, day);
        datePickerDialog.show();
    }
    private void openImageChooser() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        activityResultLauncher.launch(intent);
    }
}