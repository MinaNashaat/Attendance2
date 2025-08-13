package com.mina.attendance;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.mina.attendance.ConfessionFatherProxy.ConfessionFatherProxy;
import com.mina.attendance.ConfessionFatherProxy.ConfessionFatherProxyConcrete;

public class AddConfessionFatherActivity extends BaseActivity {

    TextInputEditText ConfessionFatherNameTextInputEditText;
    Button AddConfessionFatherBTN;
    int stage;
    ConfessionFatherProxy confessionFatherProxy;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_confession_father);

        init();

        AddConfessionFatherBTN.setOnClickListener(v -> {
            boolean check = confessionFatherProxy.AddConfessionFather(ConfessionFatherNameTextInputEditText.getText().toString() , stage , AddConfessionFatherActivity.this);
            if(check){
                Toast.makeText(AddConfessionFatherActivity.this , Constants.REGISTERSUCCESSCONFESSIONFATHER , Toast.LENGTH_SHORT).show();
                ConfessionFatherNameTextInputEditText.setText("");
            }
        });

    }

    void init(){
        ConfessionFatherNameTextInputEditText = findViewById(R.id.ConfessionFatherNameTextInputEditText);
        AddConfessionFatherBTN = findViewById(R.id.AddConfessionFatherBTN);
        stage = getIntent().getIntExtra("stage",0);
        confessionFatherProxy = new ConfessionFatherProxy();
    }
}