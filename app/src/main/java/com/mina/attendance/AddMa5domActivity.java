package com.mina.attendance;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.mina.attendance.ConfessionFatherProxy.ConfessionFatherProxy;
import com.mina.attendance.Database.nursery.ConfessionFather_nursery;
import com.mina.attendance.Database.preparatory.ConfessionFather_preparatory;
import com.mina.attendance.Database.primary.ConfessionFather_primary;
import com.mina.attendance.Database.schema.ConfessionFather;
import com.mina.attendance.Database.schema.Ma5dom;
import com.mina.attendance.Database.schema.Ma5domTime;
import com.mina.attendance.Database.secondary.ConfessionFather_secondary;
import com.mina.attendance.Database.universityِAndAlumni.ConfessionFather_universityِAndAlumni;
import com.mina.attendance.Ma5domProxy.Ma5domProxy;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import android.Manifest;
public class AddMa5domActivity extends BaseActivity {
    TextInputEditText name;
    TextInputEditText email;
    TextInputEditText address;
    TextInputEditText date_input;
    TextInputEditText editTextPhone1_ma5dom;
    TextInputEditText editTextPhone2_ma5dom;
    TextInputLayout birthDate;
    TextInputEditText notes;
    Spinner age;
    Spinner ConfessionFather;
    ImageView Ma5domIV;
    ImageView OpenCameraIV;
    ImageView BrowseGalleryIV;
    ImageView DeletePhotoIV;
    Button addMa5domBTN;
    boolean containImage;
    int stage;
    int index;
    private ActivityResultLauncher<Intent> activityResultLauncher;
    ConfessionFatherProxy confessionFatherProxy;
    List<String> ConfessionFatherListString;
    ArrayAdapter<String> ConfessionFatheradapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_ma5dom);

        init();
        AdView adView = findViewById(R.id.adViewAddMa5dom);
        MobileAds.initialize(this, initializationStatus -> {});

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
        ConfessionFatherFactory confessionFatherFactory = new ConfessionFatherFactory();
        birthDate.setEndIconOnClickListener(v -> showDatePicker());

        List<String> AgeListString = new ArrayList<>();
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

        ArrayAdapter<String> Ageadapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, AgeListString);
        Ageadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        age.setAdapter(Ageadapter);




        List<? extends ConfessionFather> ConfessionFatherList = confessionFatherFactory.getConfessionFather(stage , this);




        ConfessionFatherListString.add(Constants.CONFESSIONFATHER);
        for (int i=0 ; i<ConfessionFatherList.size();i++){
            ConfessionFatherListString.add(ConfessionFatherList.get(i).name);
        }
        ConfessionFatherListString.add(Constants.ADDCONFESSIONFATHER);
        ConfessionFatheradapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, ConfessionFatherListString);
        ConfessionFatheradapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        ConfessionFather.setAdapter(ConfessionFatheradapter);


        Ma5domProxy addMa5dom = new Ma5domProxy();
        addMa5domBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                byte[] byteArray;
                if(containImage){
                    Bitmap bitmap = ((BitmapDrawable) Ma5domIV.getDrawable()).getBitmap();
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
                    byteArray = stream.toByteArray();
                }
                else{
                    byteArray = new byte[0];
                }

                boolean check = addMa5dom.AddMa5dom(name.getText().toString() ,age.getSelectedItem().toString() ,email.getText().toString() , address.getText().toString() ,date_input.getText().toString() , ConfessionFather.getSelectedItem().toString() ,notes.getText().toString(),stage ,byteArray , containImage  , AddMa5domActivity.this,editTextPhone1_ma5dom.getText().toString() , editTextPhone2_ma5dom.getText().toString()  );
                if(check){
                    name.setText("");
                    email.setText("");
                    address.setText("");
                    date_input.setText("");
                    notes.setText("");
                    editTextPhone1_ma5dom.setText("");
                    editTextPhone2_ma5dom.setText("");
                    Ma5domIV.setImageDrawable(ContextCompat.getDrawable(AddMa5domActivity.this, R.drawable.baseline_person_24));
                    containImage = false;
                    Toast.makeText(AddMa5domActivity.this , Constants.REGISTERSUCCESS ,Toast.LENGTH_SHORT).show();
                }
                checkAndShowAd();
            }
        });


        ConfessionFather.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();

                if (selectedItem.equals(Constants.ADDCONFESSIONFATHER)) {
                    showCustomDialog();
                }

                index = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Handle the case when nothing is selected, if necessary
            }
        });

        DeletePhotoIV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Ma5domIV.setImageDrawable(ContextCompat.getDrawable(AddMa5domActivity.this, R.drawable.baseline_person_24));
                containImage = false;
            }
        });

        BrowseGalleryIV.setOnClickListener(v -> openImageChooser());

        OpenCameraIV.setOnClickListener(v -> {
            // Check and request camera permission
            if (ContextCompat.checkSelfPermission(AddMa5domActivity.this, Manifest.permission.CAMERA)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(AddMa5domActivity.this,
                        new String[]{Manifest.permission.CAMERA}, Constants.CAMERA_PERMISSION_CODE);
            } else {
                openCamera();
            }
        });

    }
    private void openImageChooser() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        activityResultLauncher.launch(intent);
    }

    void init(){
        name = findViewById(R.id.editTextName);
        email = findViewById(R.id.editTextEmail);
        address = findViewById(R.id.editTextAddress);
        date_input = findViewById(R.id.date_input);
        editTextPhone1_ma5dom = findViewById(R.id.editTextPhone1_ma5dom);
        editTextPhone2_ma5dom = findViewById(R.id.editTextPhone2_ma5dom);
        birthDate = findViewById(R.id.calendar);
        notes = findViewById(R.id.editTextnotes);
        age = findViewById(R.id.age_spinner);
        ConfessionFather = findViewById(R.id.Confession_father_spinner);
        Ma5domIV = findViewById(R.id.Ma5domIV);
        OpenCameraIV = findViewById(R.id.OpenCameraIV);
        BrowseGalleryIV = findViewById(R.id.BrowseGalleryIV);
        DeletePhotoIV = findViewById(R.id.DeletePhotoIV);
        addMa5domBTN = findViewById(R.id.addMa5domBTN);
        containImage = false;
        stage = getIntent().getIntExtra("stage",0);
        activityResultLauncher = registerForActivityResult( new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();
                        if (selectedImageUri != null) {
                            try {
                                InputStream inputStream = getContentResolver().openInputStream(selectedImageUri);
                                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                                Ma5domIV.setImageBitmap(bitmap);
                                containImage = true;
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
        );
        confessionFatherProxy = new ConfessionFatherProxy();
        ConfessionFatherListString = new ArrayList<>();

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
                Ma5domIV.setImageBitmap(imageBitmap);
                containImage = true;
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,@NonNull int[] grantResults) {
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
                AddMa5domActivity.this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    // Update the TextInputEditText with the selected date
                    String selectedDate = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    date_input.setText(selectedDate);
                },
                year, month, day);
        datePickerDialog.show();
    }
    private void showCustomDialog() {
        // Inflate the custom dialog layout
        LayoutInflater inflater = LayoutInflater.from(this);
        View view = inflater.inflate(R.layout.activity_add_confession_father, null);

        // Create AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        TextInputEditText ConfessionFatherNameTextInputEditText = view.findViewById(R.id.ConfessionFatherNameTextInputEditText);
        Button AddConfessionFatherBTN = view.findViewById(R.id.AddConfessionFatherBTN);

        // Handle Button Click
        AddConfessionFatherBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean check = confessionFatherProxy.AddConfessionFather(ConfessionFatherNameTextInputEditText.getText().toString(), stage, AddMa5domActivity.this);
                if (check) {
                    ConfessionFatherListString.remove(Constants.ADDCONFESSIONFATHER);
                    ConfessionFatherListString.add(ConfessionFatherNameTextInputEditText.getText().toString());
                    ConfessionFatherListString.add(Constants.ADDCONFESSIONFATHER);

                    ConfessionFatheradapter.notifyDataSetChanged();
                    Toast.makeText(AddMa5domActivity.this, Constants.REGISTERSUCCESSCONFESSIONFATHER, Toast.LENGTH_SHORT).show();
                }
                dialog.dismiss();
            }
        });
        // Show Dialog
        dialog.show();
    }
}