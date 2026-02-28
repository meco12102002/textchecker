package com.example.textchecker;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button compare;
    EditText text_1, text_2;

    public final static String EXTRA_MESSAGe = "edu.sti.myFirstAPp.MESSAGE";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        //initialization of buttons
        compare = findViewById(R.id.btn_compare);
        text_1 = findViewById(R.id.txt_1);
        text_2 = findViewById(R.id.txt_2);

        Intent intent = new Intent(MainActivity.this, NextActivity.class);


        //action
        compare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String result;

                if (text_1.getText().toString().equals(text_2.getText().toString())){
                    result = "The text are the samegdgfdg";

                }else{
                    result = "The text are not the same";

                }
                intent.putExtra(EXTRA_MESSAGe, result);
                startActivity(intent);

            }
        });


    }
}